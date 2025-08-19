package com.ss.android.ugc.aweme.permission;

import X.C085900Du;
import X.C086100Dw;
import X.C20690415r1;
import X.C20722415wB;
import X.C20722715wE;
import android.content.res.Resources;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.privacy.model.PrivacyActionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseDownloadPermissionController<T extends C20690415r1> extends AbsPermissionChecker<T> {
    public final boolean LJIIIIZZ = true;
    public final Resources LJIIIZ;

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final String LJ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final PrivacyActionType LJIIJJI() {
        return PrivacyActionType.DOWNLOAD;
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final boolean LJI() {
        if (!C085900Du.LIZ) {
            return false;
        }
        return true;
    }

    public BaseDownloadPermissionController() {
        Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.LJIIIZ = resources;
    }

    @Override // X.InterfaceC1349550l78
    public final void LIZ(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (C086100Dw.LIZ) {
            LJIIL(list);
        } else {
            LJIIIIZZ(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LJIIL(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("非dou+广告视频，不允许下载", AFLambdaS356S0000000_4.get$arr$(481)));
        arrayList.add(new C20722715wE("无法播放的视频，不允许下载", AFLambdaS356S0000000_4.get$arr$(482)));
        arrayList.add(new C20722715wE("server权限校验结果为隐藏", AFLambdaS401S0000000_42.get$arr$(84)));
        arrayList.add(new C20722715wE("server权限校验结果为置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 369), AFLambdaS401S0000000_42.get$arr$(85)), AFLambdaS401S0000000_42.get$arr$(86)));
    }

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LJIIIIZZ(List<C20722715wE<T>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("videoControl为空或preventDownloadType == 5 || >7，不允许下载", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 358)));
        arrayList.add(new C20722715wE("未命中解耦实验的，非公开或者私密账号视频，不允许下载", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 366)));
        arrayList.add(new C20722715wE("直播回放，不允许下载", AFLambdaS386S0000000_28.get$arr$(101)));
        arrayList.add(new C20722715wE("一闪而过，不允许下载", AFLambdaS356S0000000_4.get$arr$(478)));
        arrayList.add(new C20722715wE("付费视频，不允许下载", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 367), null), AFLambdaS356S0000000_4.get$arr$(479)));
        arrayList.add(new C20722715wE("自律委员会审核中视频,警告视频，不允许下载", AFLambdaS386S0000000_28.get$arr$(102)));
        arrayList.add(new C20722715wE("不能分享的视频，不允许下载", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 368)));
        arrayList.add(new C20722715wE("非dou+广告视频，不允许下载", AFLambdaS356S0000000_4.get$arr$(480)));
        arrayList.add(new C20722715wE("无法播放的视频，不允许下载", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 349)));
        arrayList.add(new C20722715wE("不合法的转发视频，不允许下载", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 350)));
        arrayList.add(new C20722715wE("preventDownloadType ==3 || == 6，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 351), null), new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 352)));
        arrayList.add(new C20722715wE("preventDownloadType == 1，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 353), null), new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 354)));
        arrayList.add(new C20722715wE("preventDownloadType == 2 || == 7，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 355), AFLambdaS356S0000000_4.get$arr$(476)), new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 356)));
        arrayList.add(new C20722715wE("转发新框架新框架下的结构", new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 357)));
        arrayList.add(new C20722715wE("preventDownloadType == 4，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 359), null), new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 360)));
        arrayList.add(new C20722715wE("aweme.isPreventDownload true，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 361), null), AFLambdaS401S0000000_42.get$arr$(82)));
        arrayList.add(new C20722715wE("aweme.downloadStatus != AwemeStatus.DownloadStatus.ALLOW_DOWNLOAD，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 362), null), AFLambdaS401S0000000_42.get$arr$(83)));
        arrayList.add(new C20722715wE("非原生ADX广告，置灰", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 363), null), AFLambdaS356S0000000_4.get$arr$(477)));
        arrayList.add(new C20722715wE("allow_dwonload 为false ，不允许下载", new C20722415wB(new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 364), null), new ALambdaS926S0100000_42((BaseDownloadPermissionController) this, 365)));
    }
}
