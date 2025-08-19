package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.download.DownloadManagementModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.DownloadManagementManager;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes35.dex */
public class DownloadManagementManager {

    public static class SingleTonHolder {
        public static DownloadManagementManager INSTANCE = new DownloadManagementManager();
    }

    private int compareTime(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return 1;
        }
        return j3 > 0 ? -1 : 0;
    }

    public DownloadManagementManager() {
    }

    public static DownloadManagementManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public List<DownloadManagementModel> getDownloadManagementAppList() {
        List<DownloadInfo> allDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getAllDownloadInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getManagementDownloadingTask(allDownloadInfo));
        arrayList.addAll(getManagementDownloadedTask(allDownloadInfo));
        arrayList.addAll(getManagementInstalledTask(allDownloadInfo));
        return arrayList;
    }

    private ArrayList<DownloadManagementModel> getFilteredDownloadManagementModelList(List<DownloadManagementModel> list) {
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: X.11UX
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DownloadManagementManager.lambda$getFilteredDownloadManagementModelList$1((DownloadManagementModel) obj, (DownloadManagementModel) obj2);
            }
        });
        treeSet.addAll(list);
        return new ArrayList<>(treeSet);
    }

    public boolean checkMimeType(DownloadInfo downloadInfo) {
        if (!com.ss.android.download.api.utils.ToolUtils.isApkDownloadUrl(downloadInfo.getUrl()) && !AppDownloadUtils.isApkMineType(downloadInfo.getMimeType())) {
            return false;
        }
        return true;
    }

    private String getDownloadManagementModels(List<DownloadManagementModel> list) {
        StringBuilder sb = new StringBuilder();
        for (DownloadManagementModel downloadManagementModel : list) {
            sb.append(downloadManagementModel.getDownloadModel().getPackageName());
            sb.append("---");
            sb.append(downloadManagementModel.getDownloadModel().getId());
            sb.append("\n");
        }
        return sb.toString();
    }

    private List<DownloadManagementModel> getManagementInstalledTask(List<DownloadInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (GlobalInfo.getContext() == null) {
            return arrayList;
        }
        if (list != null) {
            ModelManager.getInstance().mergeDownloadList(list);
        }
        List<DownloadManagementModel> managementDownloadingTask = getManagementDownloadingTask(list);
        List<DownloadManagementModel> managementDownloadedTask = getManagementDownloadedTask(list);
        Iterator it = new ArrayList(ModelManager.getInstance().getAllNativeModels().values()).iterator();
        while (it.hasNext()) {
            NativeDownloadModel nativeDownloadModel = (NativeDownloadModel) it.next();
            if (nativeDownloadModel.getDownloadMode() != 2 && ToolUtils.isInstalledApp(nativeDownloadModel) && !checkPkgInfoIsExist(arrayList, nativeDownloadModel) && !checkIdExist(managementDownloadingTask, nativeDownloadModel) && !checkIdExist(managementDownloadedTask, nativeDownloadModel)) {
                arrayList.add(generateDownloadManagementModel(nativeDownloadModel, 4));
            }
        }
        sortByDate(arrayList, 3);
        return getFilteredDownloadManagementModelList(arrayList);
    }

    public List<DownloadManagementModel> getManagementDownloadedTask(List<DownloadInfo> list) {
        NativeDownloadModel nativeModelByInfo;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (GlobalInfo.getContext() != null && list != null && list.size() != 0) {
            for (DownloadInfo downloadInfo : list) {
                if (checkMimeType(downloadInfo) && -3 == downloadInfo.getStatus() && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && !ToolUtils.isInstalledApp(nativeModelByInfo)) {
                    if (nativeModelByInfo.getDownloadFinishDate() == 0) {
                        nativeModelByInfo.getModel().setDownloadFinishDate(downloadInfo.getDownloadFinishTimeStamp());
                    }
                    nativeModelByInfo.getModel().setHasDoInstallation(downloadInfo.isHasDoInstallation() ? 1 : 0);
                    if (!DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName()) && !checkPkgInfoIsExist(arrayList3, nativeModelByInfo) && !checkPkgInfoIsExist(arrayList2, nativeModelByInfo)) {
                        if (downloadInfo.isHasDoInstallation()) {
                            arrayList3.add(generateDownloadManagementModel(nativeModelByInfo, 3));
                        } else {
                            arrayList2.add(generateDownloadManagementModel(nativeModelByInfo, 3));
                        }
                    }
                }
            }
            sortByDate(arrayList2, 2);
            sortByDate(arrayList3, 2);
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            return getFilteredDownloadManagementModelList(arrayList);
        }
        return arrayList;
    }

    public List<DownloadManagementModel> getManagementDownloadingTask(List<DownloadInfo> list) {
        NativeDownloadModel nativeModelByInfo;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (list != null && list.size() != 0) {
            for (DownloadInfo downloadInfo : list) {
                if (checkMimeType(downloadInfo) && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && nativeModelByInfo.getDownloadFinishDate() == 0) {
                    if (nativeModelByInfo.getDownloadStartDate() == 0) {
                        nativeModelByInfo.getModel().setDownloadStartDate(downloadInfo.getDownloadStartTimeStamp());
                    }
                    if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                        if (nativeModelByInfo.getCallScene() != 9 && nativeModelByInfo.getCallScene() != 10) {
                            arrayList2.add(generateDownloadManagementModel(nativeModelByInfo, 2));
                        } else {
                            arrayList2.add(generateDownloadManagementModel(nativeModelByInfo, 1));
                        }
                    }
                    if ((-2 == downloadInfo.getStatus() || -5 == downloadInfo.getStatus()) && nativeModelByInfo.getDownloadFinishTimeStamp() == 0) {
                        arrayList3.add(generateDownloadManagementModel(nativeModelByInfo, 2));
                    }
                    if (DownloadStatus.isFailedStatus(downloadInfo.getStatus()) || DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                        if (!ToolUtils.isInstalledApp(nativeModelByInfo)) {
                            arrayList4.add(generateDownloadManagementModel(nativeModelByInfo, 2));
                        }
                    }
                }
            }
            sortByDate(arrayList2, 1);
            sortByDate(arrayList3, 1);
            sortByDate(arrayList4, 1);
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            arrayList.addAll(arrayList4);
            return getFilteredDownloadManagementModelList(arrayList);
        }
        return arrayList;
    }

    private void sortByDate(List<DownloadManagementModel> list, final int i) {
        Collections.sort(list, new Comparator() { // from class: X.11UY
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.lambda$sortByDate$0(i, (DownloadManagementModel) obj, (DownloadManagementModel) obj2);
            }
        });
    }

    private DownloadManagementModel generateDownloadManagementModel(NativeDownloadModel nativeDownloadModel, int i) {
        DownloadManagementModel downloadManagementModel = new DownloadManagementModel();
        downloadManagementModel.setDownloadModel(nativeDownloadModel.getModel());
        downloadManagementModel.setDownloadController(nativeDownloadModel.getController());
        downloadManagementModel.setDownloadEventConfig(nativeDownloadModel.getEvent());
        downloadManagementModel.setmTabType(i);
        return downloadManagementModel;
    }

    public static /* synthetic */ int lambda$getFilteredDownloadManagementModelList$1(DownloadManagementModel downloadManagementModel, DownloadManagementModel downloadManagementModel2) {
        return Long.compare(downloadManagementModel.getDownloadModel().getId(), downloadManagementModel2.getDownloadModel().getId());
    }

    private boolean checkIdExist(List<DownloadManagementModel> list, NativeDownloadModel nativeDownloadModel) {
        if (list != null && list.size() > 0) {
            Iterator<DownloadManagementModel> it = list.iterator();
            while (it.hasNext()) {
                if (nativeDownloadModel.getId() == it.next().getDownloadModel().getId()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean checkPkgInfoIsExist(List<DownloadManagementModel> list, NativeDownloadModel nativeDownloadModel) {
        if (list != null && list.size() > 0) {
            for (DownloadManagementModel downloadManagementModel : list) {
                if (!TextUtils.isEmpty(nativeDownloadModel.getPackageName()) && nativeDownloadModel.getPackageName().equals(downloadManagementModel.getDownloadModel().getPackageName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$sortByDate$0(int i, DownloadManagementModel downloadManagementModel, DownloadManagementModel downloadManagementModel2) {
        if ((downloadManagementModel.getDownloadModel() instanceof AdDownloadModel) && (downloadManagementModel2.getDownloadModel() instanceof AdDownloadModel)) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return compareTime(((AdDownloadModel) downloadManagementModel.getDownloadModel()).getInstalledDate(), ((AdDownloadModel) downloadManagementModel2.getDownloadModel()).getInstalledDate());
                    }
                    return 0;
                }
                return compareTime(((AdDownloadModel) downloadManagementModel.getDownloadModel()).getDownloadFinishDate(), ((AdDownloadModel) downloadManagementModel2.getDownloadModel()).getDownloadFinishDate());
            }
            return compareTime(((AdDownloadModel) downloadManagementModel.getDownloadModel()).getDownloadStartDate(), ((AdDownloadModel) downloadManagementModel2.getDownloadModel()).getDownloadStartDate());
        }
        return 0;
    }
}
