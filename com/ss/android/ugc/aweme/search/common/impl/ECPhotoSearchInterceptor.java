package com.ss.android.ugc.aweme.search.common.impl;

import X.C1178380gf3;
import X.C1184050goC;
import X.C1198360hBH;
import X.C1198370hBI;
import X.C1198580hBd;
import X.C1198670hBm;
import X.C1200190hEE;
import X.C1218180hhF;
import X.C526720KeR;
import X.InterfaceC1894670zIM;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.search.common.impl.ECPhotoSearchInterceptor;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchContainerDialogFragment;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchDialogFragment;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchContainerDialogV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public final class ECPhotoSearchInterceptor {
    public static final ECPhotoSearchInterceptor LIZ = new ECPhotoSearchInterceptor();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f2  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(android.content.Context r24, com.bytedance.router.RouteIntent r25, int r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.impl.ECPhotoSearchInterceptor.LIZLLL(android.content.Context, com.bytedance.router.RouteIntent, int):boolean");
    }

    public static List LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                    }
                    return arrayList;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecp3", "gparli", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final void LIZJ(PhotoEnterModel photoEnterModel) throws Throwable {
        Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(C526720KeR.LIZ(photoEnterModel.getLocalFilePath())), this);
        if (bitmapLJ != null) {
            byte[] bArrLIZJ = C1218180hhF.LIZJ(95, bitmapLJ);
            String searchEntrance = photoEnterModel.getSearchEntrance();
            if (searchEntrance == null && (searchEntrance = photoEnterModel.getEnterFromSecond()) == null) {
                searchEntrance = "";
            }
            if (C1200190hEE.LIZ(searchEntrance)) {
                PhotoSearchRepoV1 photoSearchRepoV1 = new PhotoSearchRepoV1();
                photoSearchRepoV1.LIZIZ = photoEnterModel;
                photoSearchRepoV1.LIZJ = C1178380gf3.LIZ;
                C1198370hBI.LIZ(photoEnterModel, photoSearchRepoV1, bArrLIZJ);
                return;
            }
            PhotoSearchRepo photoSearchRepo = new PhotoSearchRepo();
            photoSearchRepo.LIZIZ = photoEnterModel;
            photoSearchRepo.LIZJ = C1178380gf3.LIZ;
            C1198360hBH.LIZ(photoEnterModel, photoSearchRepo, bArrLIZJ);
        }
    }

    public static void LIZIZ(PhotoEnterModel photoEnterModel, PhotoSearchUIConfig styleConfig) {
        Object obj;
        try {
            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTopActivity: ");
            if (activityLIZIZ != null) {
                obj = activityLIZIZ;
            } else {
                obj = "null";
            }
            sb.append(obj);
            C1184050goC.LIZIZ(StringBuilderCache.release(sb));
            if (activityLIZIZ == null) {
                C1184050goC.LIZIZ("launchDialog: activity is null");
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) activityLIZIZ;
            Integer specialInteractionType = photoEnterModel.getSpecialInteractionType();
            String str = "";
            if (specialInteractionType != null && specialInteractionType.intValue() == 1) {
                String searchEntrance = photoEnterModel.getSearchEntrance();
                if (searchEntrance != null || (searchEntrance = photoEnterModel.getEnterFromSecond()) != null) {
                    str = searchEntrance;
                }
                if (C1200190hEE.LIZ(str)) {
                    PhotoSearchContainerDialogV1Fragment.Companion.getClass();
                    Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
                    PhotoSearchContainerDialogV1Fragment photoSearchContainerDialogV1Fragment = new PhotoSearchContainerDialogV1Fragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("param", photoEnterModel);
                    bundle.putSerializable("style_config", styleConfig);
                    photoSearchContainerDialogV1Fragment.setArguments(bundle);
                    photoSearchContainerDialogV1Fragment.show(fragmentActivity.getSupportFragmentManager(), "ec_photo_search_dialog_container_fragment");
                    return;
                }
                PhotoSearchContainerDialogFragment.Companion.getClass();
                Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
                PhotoSearchContainerDialogFragment photoSearchContainerDialogFragment = new PhotoSearchContainerDialogFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("param", photoEnterModel);
                bundle2.putSerializable("style_config", styleConfig);
                photoSearchContainerDialogFragment.setArguments(bundle2);
                photoSearchContainerDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "ec_photo_search_dialog_container_fragment");
                return;
            }
            String searchEntrance2 = photoEnterModel.getSearchEntrance();
            if (searchEntrance2 != null || (searchEntrance2 = photoEnterModel.getEnterFromSecond()) != null) {
                str = searchEntrance2;
            }
            if (C1200190hEE.LIZ(str)) {
                C1184050goC.LIZIZ("open dialog v1");
                PhotoSearchDialogV1Fragment.Companion.getClass();
                Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
                PhotoSearchDialogV1Fragment photoSearchDialogV1Fragment = new PhotoSearchDialogV1Fragment();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("param", photoEnterModel);
                bundle3.putSerializable("style_config", styleConfig);
                photoSearchDialogV1Fragment.setArguments(bundle3);
                photoSearchDialogV1Fragment.show(fragmentActivity.getSupportFragmentManager(), "ec_photo_search_dialog_container_fragment");
                return;
            }
            C1184050goC.LIZIZ("open dialog");
            PhotoSearchDialogFragment.Companion.getClass();
            Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
            PhotoSearchDialogFragment photoSearchDialogFragment = new PhotoSearchDialogFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putSerializable("param", photoEnterModel);
            bundle4.putSerializable("style_config", styleConfig);
            photoSearchDialogFragment.setArguments(bundle4);
            photoSearchDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "ec_photo_search_dialog_container_fragment");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecp3", "laudi", "java/lang/Exception", ProfileManager.VERSION);
            C1184050goC.LIZ("open dialog error", e);
        }
    }

    public static void LJ(final PhotoEnterModel photoEnterModel, PhotoSearchUIConfig photoSearchUIConfig, int i) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        String localFilePath = photoEnterModel.getLocalFilePath();
        String searchImageUrl = photoEnterModel.getSearchImageUrl();
        String str = "";
        if (Utils.LJIJJ(photoEnterModel)) {
            String searchEntrance = photoEnterModel.getSearchEntrance();
            if (searchEntrance != null || (searchEntrance = photoEnterModel.getEnterFromSecond()) != null) {
                str = searchEntrance;
            }
            if (C1200190hEE.LIZ(str)) {
                PhotoSearchRepoV1 photoSearchRepoV1 = new PhotoSearchRepoV1();
                photoSearchRepoV1.LIZIZ = photoEnterModel;
                photoSearchRepoV1.LIZJ = C1178380gf3.LIZ;
                C1198370hBI.LIZ(photoEnterModel, photoSearchRepoV1, null);
                return;
            }
            PhotoSearchRepo photoSearchRepo = new PhotoSearchRepo();
            photoSearchRepo.LIZIZ = photoEnterModel;
            photoSearchRepo.LIZJ = C1178380gf3.LIZ;
            C1198360hBH.LIZ(photoEnterModel, photoSearchRepo, null);
            return;
        }
        if (!TextUtils.isEmpty(searchImageUrl)) {
            boolean resultPanelRightAnim = photoSearchUIConfig.getResultPanelRightAnim();
            if (i == 10 ? !(!Utils.LJIJJLI(photoEnterModel.getSearchEntrance(), photoEnterModel.getSearchChannel(), resultPanelRightAnim) || !Utils.LJIIIIZZ(photoEnterModel)) : Utils.LJIIIIZZ(photoEnterModel)) {
                String searchEntrance2 = photoEnterModel.getSearchEntrance();
                if (searchEntrance2 != null || (searchEntrance2 = photoEnterModel.getEnterFromSecond()) != null) {
                    str = searchEntrance2;
                }
                if (C1200190hEE.LIZ(str)) {
                    PhotoSearchRepoV1 photoSearchRepoV12 = new PhotoSearchRepoV1();
                    photoSearchRepoV12.LIZIZ = photoEnterModel;
                    photoSearchRepoV12.LIZJ = C1178380gf3.LIZ;
                    C1198370hBI.LIZ(photoEnterModel, photoSearchRepoV12, null);
                    return;
                }
                PhotoSearchRepo photoSearchRepo2 = new PhotoSearchRepo();
                photoSearchRepo2.LIZIZ = photoEnterModel;
                photoSearchRepo2.LIZJ = C1178380gf3.LIZ;
                C1198360hBH.LIZ(photoEnterModel, photoSearchRepo2, null);
                return;
            }
        }
        if (!TextUtils.isEmpty(searchImageUrl)) {
            Intrinsics.checkNotNull(searchImageUrl);
            C1198580hBd.LIZ(new InterfaceC1894670zIM() { // from class: X.0hBg
                @Override // X.InterfaceC1894670zIM
                public final void onError() {
                }

                @Override // X.InterfaceC1894670zIM
                public final void onFinish(String path) throws Throwable {
                    Intrinsics.checkNotNullParameter(path, "path");
                    PhotoEnterModel photoEnterModel2 = photoEnterModel;
                    if (photoEnterModel2 != null) {
                        photoEnterModel2.setLocalFilePath(path);
                    }
                    ECPhotoSearchInterceptor.LIZ.LIZJ(photoEnterModel);
                }
            }, searchImageUrl);
        } else {
            if (TextUtils.isEmpty(localFilePath)) {
                return;
            }
            C1198670hBm.LIZ.getClass();
            ExecutorService executorServiceLIZ = C1198670hBm.LIZ();
            if (executorServiceLIZ == null) {
                return;
            }
            executorServiceLIZ.execute(new Runnable() { // from class: X.0hBi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    ECPhotoSearchInterceptor.LIZ.LIZJ(photoEnterModel);
                }
            });
        }
    }
}
