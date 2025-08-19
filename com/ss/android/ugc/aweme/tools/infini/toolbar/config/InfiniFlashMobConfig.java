package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0RDW;
import X.C0TSE;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3165014m;
import X.C420420GTt;
import X.C430240GnD;
import X.C500380Jd3;
import X.C559490LqC;
import X.C680150QfK;
import X.C680170QfM;
import X.C690550Qw6;
import X.C738790Sri;
import X.InterfaceC497690JWy;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import X.InterfaceC739180SsL;
import X.InterfaceC765020Tsv;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniInfoStickerTypeHelperKt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniFlashMobConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] s;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13561m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1107b3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083262;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1107b3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.FLASH_MOB;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13561m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.o.getValue(this, s[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (InfiniInfoStickerTypeHelperKt.LIZIZ(LJJJJ(), (InterfaceC729650Scy) this.q.getValue(this, s[2]))) {
            if ((CreationReviewerExtKt.LLZZLLIL(LJJJJ()) || C3165014m.LIZ()) && !C2317371Fga.LJIJI.isOverSeaUser()) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniFlashMobConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniFlashMobConfig.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniFlashMobConfig.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniFlashMobConfig.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        int i;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobMobHelper flashMobMobHelper = FlashMobMobHelper.LIZ;
        String contentSource = LJJJJ().getEditReportModel().getContentSource();
        String contentType = LJJJJ().getEditReportModel().getContentType();
        String creationId = LJJJJ().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        String shootWay = LJJJJ().getEditReportModel().getShootWay();
        InteractStickerStruct flashMobStruct = LJJJJ().getEditReportModel().getFlashMobStruct();
        int i2 = 0;
        if (flashMobStruct != null && FlashMobMobHelper.LIZ(flashMobStruct)) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i ^ 1;
        InteractStickerStruct flashMobStruct2 = LJJJJ().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct2 != null && flashMobStruct2.flashMobInfo != null) {
            i2 = 1;
        }
        InteractStickerStruct flashMobStruct3 = LJJJJ().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct3 != null && (flashMobInfoStruct = flashMobStruct3.flashMobInfo) != null) {
            str = flashMobInfoStruct.id;
        } else {
            str = null;
        }
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(265);
        flashMobMobHelper.getClass();
        FlashMobMobHelper.LIZIZ("flash_mob_entrance_show", "video_edit_page", contentSource, contentType, creationId, shootWay, null, i3, i2, str, null, aFLambdaS373S0000000_17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean zIsLogin;
        T t2;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC739180SsL flashMobStickerEditApi;
        InterfaceC497690JWy accountService;
        super.onClick(view);
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) null, 12)), new ALambdaS848S0100000_17(this, 854));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            C559490LqC.LIZIZ(10L);
            C680150QfK c680150QfK = this.p;
            KProperty<?>[] kPropertyArr = s;
            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) c680150QfK.getValue(this, kPropertyArr[1]);
            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                flashMobStickerEditApi.x80();
            }
            InterfaceC739180SsL flashMobStickerEditApi2 = ((InterfaceC730710Seg) this.p.getValue(this, kPropertyArr[1])).hf0().getFlashMobStickerEditApi();
            if (flashMobStickerEditApi2 != null) {
                flashMobStickerEditApi2.yr0(null, new C738790Sri("click_button", SystemClock.elapsedRealtime()));
            }
            FlashMobMobHelper.LJFF(((EditStickerAdaptApi) this.p.getValue(this, kPropertyArr[1])).jy().LIZLLL(), "click_button");
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C690550Qw6.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C690550Qw6.LIZ().LIZJ();
    }

    public InfiniFlashMobConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13561m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.r = C680170QfM.LIZ(diContainer, C0TSE.class);
    }
}
