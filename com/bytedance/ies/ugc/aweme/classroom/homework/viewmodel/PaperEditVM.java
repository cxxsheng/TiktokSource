package com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel;

import X.AbstractC1831780xev;
import X.C0UQN;
import X.C0UQO;
import X.C0UQP;
import X.C0UQQ;
import X.C0X0O;
import X.C1828780xa5;
import X.C1828800xa7;
import X.C1831660xej;
import X.C1831700xen;
import X.C842850WvA;
import X.C842870WvC;
import X.C843850Wwm;
import X.InterfaceC21425518mI;
import X.InterfaceC842860WvB;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.model.PaperEditRouterParam;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aweme.classroom.homework.CommonLogParams;
import com.bytedance.ies.ugc.aweme.classroom.homework.constant.SubmitStatus;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.HomeworkDraft;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.UploadStatus;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.UploadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class PaperEditVM extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public String a;
    public PaperEditRouterParam b;
    public CommonLogParams c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 131));
    public final MutableLiveData<C1831700xen> e = new MutableLiveData<>();
    public final MutableLiveData<C1831660xej> f = new MutableLiveData<>();
    public final MutableLiveData<HomeworkDraft> g = new MutableLiveData<>();
    public final MutableLiveData<SubmitStatus> h = new MutableLiveData<>();

    public final boolean Yk1() {
        List<C1831660xej> list;
        C1831700xen value = this.e.getValue();
        if (value != null && (list = value.LIZ) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1831660xej) it.next()).LIZLLL, C1828780xa5.LIZ)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel.PaperEditVM.bl1(java.lang.String):void");
    }

    public final void Zk1(int i2, boolean z) {
        String str;
        String str2;
        CommonLogParams commonLogParams = this.c;
        PaperEditRouterParam paperEditRouterParam = null;
        if (commonLogParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonLogParams");
            commonLogParams = null;
        }
        HashMap<String, String> commonParams = commonLogParams.getCommonParams();
        PaperEditRouterParam paperEditRouterParam2 = this.b;
        if (paperEditRouterParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam2 = null;
        }
        String strValueOf = String.valueOf(paperEditRouterParam2.getCourseId());
        PaperEditRouterParam paperEditRouterParam3 = this.b;
        if (paperEditRouterParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam3 = null;
        }
        String courseName = paperEditRouterParam3.getCourseName();
        PaperEditRouterParam paperEditRouterParam4 = this.b;
        if (paperEditRouterParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam4 = null;
        }
        String strValueOf2 = String.valueOf(paperEditRouterParam4.getPaperId());
        PaperEditRouterParam paperEditRouterParam5 = this.b;
        if (paperEditRouterParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
        } else {
            paperEditRouterParam = paperEditRouterParam5;
        }
        String strValueOf3 = String.valueOf(paperEditRouterParam.getItemId());
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str = "unknown";
                } else {
                    str = "audio";
                }
            } else {
                str = "picture";
            }
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("course_id", strValueOf, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("course_name", courseName, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("paper_id", strValueOf2, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("item_id", strValueOf3, C842850WvA.LIZIZ);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("upload_status", str2, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("material_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_homework_material_upload_status", c842870WvC.LIZ);
    }

    public final void al1(String textContent, boolean z) {
        List<C1831660xej> list;
        List<C1831660xej> list2;
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        PaperEditRouterParam paperEditRouterParam = null;
        if (z) {
            C1831700xen value = this.e.getValue();
            if (value != null && (list2 = value.LIZ) != null) {
                for (C1831660xej c1831660xej : list2) {
                    AbstractC1831780xev<?> abstractC1831780xev = c1831660xej.LIZJ;
                    if (abstractC1831780xev != null) {
                        abstractC1831780xev.LIZIZ();
                        abstractC1831780xev.LIZ();
                    }
                    c1831660xej.LIZJ = null;
                }
            }
        } else if (Yk1()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C1831700xen value2 = this.e.getValue();
        if (value2 != null && (list = value2.LIZ) != null) {
            for (C1831660xej c1831660xej2 : list) {
                int iLJ = c1831660xej2.LIZ.LJ();
                if (iLJ != 1) {
                    if (iLJ != 2) {
                        if (iLJ == 3) {
                            arrayList3.add(c1831660xej2);
                        }
                    } else {
                        arrayList2.add(c1831660xej2);
                    }
                } else {
                    arrayList.add(c1831660xej2);
                }
            }
        }
        HomeworkDraft homeworkDraft = new HomeworkDraft();
        homeworkDraft.LIZ = HomeworkDraft.From.SAVE;
        PaperEditRouterParam paperEditRouterParam2 = this.b;
        if (paperEditRouterParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
        } else {
            paperEditRouterParam = paperEditRouterParam2;
        }
        homeworkDraft.LIZIZ = paperEditRouterParam.getItemId();
        homeworkDraft.LIZJ = textContent;
        homeworkDraft.LIZLLL = arrayList;
        homeworkDraft.LJ = arrayList2;
        homeworkDraft.LJFF = arrayList3;
        ((IHostHomework) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(IHostHomework.class))).saveDraft((String) this.d.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(homeworkDraft.LIZIZ()));
        this.g.postValue(homeworkDraft);
    }

    public final void cl1(final C1831660xej c1831660xej, boolean z) {
        boolean z2;
        UploadStatus.FailReason failReason;
        String str;
        C0UQO c0uqq;
        String strLIZIZ = c1831660xej.LIZ.LIZIZ();
        if (!(c1831660xej.LIZLLL instanceof C1828800xa7) || LoaderUtil.INSTANCE.isNotNullOrEmpty(c1831660xej.LIZIZ)) {
            return;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        PaperEditRouterParam paperEditRouterParam = null;
        if (z2 || !FileUtils.exists(strLIZIZ)) {
            failReason = UploadStatus.FailReason.FILE_NOT_EXISTS;
        } else if (c1831660xej.LIZ.LJ() == 2 && c1831660xej.LIZ.LIZLLL() > 31457280) {
            failReason = UploadStatus.FailReason.OVER_IMAGE_SIZE;
        } else if (c1831660xej.LIZ.LJ() == 1 && c1831660xej.LIZ.LIZLLL() > 2147483648L) {
            failReason = UploadStatus.FailReason.OVER_VIDEO_SIZE;
        } else if (c1831660xej.LIZ.LJ() == 3 && c1831660xej.LIZ.LIZLLL() > 52428800) {
            failReason = UploadStatus.FailReason.OVER_AUDIO_SIZE;
        } else {
            failReason = null;
        }
        if (failReason != null) {
            c1831660xej.LIZLLL = new C1828800xa7(failReason);
            if (z) {
                this.f.setValue(c1831660xej);
                return;
            }
            return;
        }
        if (c1831660xej.LIZJ == null) {
            int iLJ = c1831660xej.LIZ.LJ();
            if (iLJ != 1) {
                if (iLJ != 2) {
                    if (iLJ != 3) {
                        return;
                    }
                    Intrinsics.checkNotNull(strLIZIZ);
                    c0uqq = new C0UQQ(strLIZIZ);
                    c1831660xej.LIZJ = C0UQP.LIZ(c0uqq);
                } else {
                    Intrinsics.checkNotNull(strLIZIZ);
                    c0uqq = new C0UQN(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ));
                    c1831660xej.LIZJ = C0UQP.LIZ(c0uqq);
                }
            } else {
                Intrinsics.checkNotNull(strLIZIZ);
                c0uqq = new C0UQQ(strLIZIZ);
                c1831660xej.LIZJ = C0UQP.LIZ(c0uqq);
            }
        }
        int iLJ2 = c1831660xej.LIZ.LJ();
        CommonLogParams commonLogParams = this.c;
        if (commonLogParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonLogParams");
            commonLogParams = null;
        }
        HashMap<String, String> commonParams = commonLogParams.getCommonParams();
        PaperEditRouterParam paperEditRouterParam2 = this.b;
        if (paperEditRouterParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam2 = null;
        }
        String strValueOf = String.valueOf(paperEditRouterParam2.getCourseId());
        PaperEditRouterParam paperEditRouterParam3 = this.b;
        if (paperEditRouterParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam3 = null;
        }
        String courseName = paperEditRouterParam3.getCourseName();
        PaperEditRouterParam paperEditRouterParam4 = this.b;
        if (paperEditRouterParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
            paperEditRouterParam4 = null;
        }
        String strValueOf2 = String.valueOf(paperEditRouterParam4.getPaperId());
        PaperEditRouterParam paperEditRouterParam5 = this.b;
        if (paperEditRouterParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerParam");
        } else {
            paperEditRouterParam = paperEditRouterParam5;
        }
        String strValueOf3 = String.valueOf(paperEditRouterParam.getItemId());
        if (iLJ2 != 1) {
            if (iLJ2 != 2) {
                if (iLJ2 != 3) {
                    str = "unknown";
                } else {
                    str = "audio";
                }
            } else {
                str = "picture";
            }
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("course_id", strValueOf, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("course_name", courseName, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("paper_id", strValueOf2, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("item_id", strValueOf3, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("material_type", str, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_homework_material_upload", c842870WvC.LIZ);
        C1828780xa5 c1828780xa5 = C1828780xa5.LIZ;
        Intrinsics.checkNotNullParameter(c1828780xa5, "<set-?>");
        c1831660xej.LIZLLL = c1828780xa5;
        AbstractC1831780xev<?> abstractC1831780xev = c1831660xej.LIZJ;
        if (abstractC1831780xev != null) {
            abstractC1831780xev.LIZJ(new InterfaceC21425518mI() { // from class: X.0xel
                @Override // X.InterfaceC21425518mI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZ() {
                    c1831660xej.getClass();
                    this.f.setValue(c1831660xej);
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZJ(UploadException exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C1831660xej c1831660xej2 = c1831660xej;
                    C1828800xa7 c1828800xa7 = new C1828800xa7(UploadStatus.FailReason.UPLOAD_FAIL);
                    c1831660xej2.getClass();
                    c1831660xej2.LIZLLL = c1828800xa7;
                    this.f.setValue(c1831660xej);
                    this.Zk1(c1831660xej.LIZ.LJ(), false);
                    ((IBaseHostALog) C0X0O.LIZJ(IHostALog.class)).e("log_tag_homework", "PaperEditVM.tryUpload -> Upload fail:");
                    IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZJ(IHostALog.class);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" -mediaInfo: ");
                    Lazy lazy = GsonUtils.LIZ;
                    sb.append(GsonUtils.LIZ(c1831660xej));
                    iBaseHostALog.e("log_tag_homework", StringBuilderCache.release(sb));
                    IBaseHostALog iBaseHostALog2 = (IBaseHostALog) C0X0O.LIZJ(IHostALog.class);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" -errorMsg: ");
                    sb2.append(exception.getMessage());
                    iBaseHostALog2.e("log_tag_homework", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC21425518mI
                public final void onUploadSuccess(String response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (c1831660xej.LIZ.LJ() == 2) {
                        return;
                    }
                    try {
                        LIZIZ(0, JSONObjectProtectorUtils.getString(new JSONObject(response), "vid"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.vie1.PaperEditVM$tryUpload$2", "onUploadSuccess", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        LIZJ(new UploadException(0, message, e));
                    }
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZIZ(int i2, String str2) {
                    C1831660xej c1831660xej2 = c1831660xej;
                    C1828790xa6 c1828790xa6 = C1828790xa6.LIZ;
                    c1831660xej2.getClass();
                    Intrinsics.checkNotNullParameter(c1828790xa6, "<set-?>");
                    c1831660xej2.LIZLLL = c1828790xa6;
                    C1831660xej c1831660xej3 = c1831660xej;
                    c1831660xej3.LIZIZ = str2;
                    this.f.setValue(c1831660xej3);
                    this.Zk1(c1831660xej.LIZ.LJ(), true);
                }
            });
        }
    }
}
