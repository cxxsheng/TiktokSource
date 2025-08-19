package com.ss.android.ugc.aweme.tools.infini.social;

import X.C0GKD;
import X.C0GOD;
import X.C0SZ4;
import X.C0TD2;
import X.C761350Tn0;
import X.C849203Dj;
import X.InterfaceC419010GOi;
import X.InterfaceC730710Seg;
import X.InterfaceC732090Sgu;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CameraAbilityEditDependImp implements ISocialCameraEditDepend {
    public static volatile CameraAbilityEditDependImp LIZ;

    public static CameraAbilityEditDependImp LJFF() {
        if (LIZ == null) {
            synchronized (CameraAbilityEditDependImp.class) {
                if (LIZ == null) {
                    LIZ = new CameraAbilityEditDependImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZLLL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ((InfiniNextApi) diContainer.LJII(null, InfiniNextApi.class)).BW0(false);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZJ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        C0TD2 c0td2 = (C0TD2) diContainer.LJIILIIL(null, C0TD2.class);
        if (C0GKD.LIZ()) {
            if (c0td2 != null) {
                c0td2.bU0(QuickStoryPublishScene.EDIT_BOTTOM_BAR);
                return;
            }
            return;
        }
        ((InfiniNextApi) diContainer.LJII(null, InfiniNextApi.class)).Rs(System.currentTimeMillis(), false);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZIZ(ObjectContainer diContainer, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (view == null) {
            return;
        }
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0GOD c0god = (C0GOD) ((InterfaceC419010GOi) objLJII).B41(C0GOD.class);
        if (c0god != null) {
            c0god.MG0(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LJ(int i, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) ((InterfaceC419010GOi) objLJII).B41(InfiniWindowsPreviewApi.class);
        if (infiniWindowsPreviewApi == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5();
        for (InterfaceC741680SwN interfaceC741680SwN : infiniWindowsPreviewApi.Ae().LJJIJLIJ()) {
            if (interfaceC741680SwN.getData().getCanvasBgData() == null) {
                interfaceC741680SwN.getData().setCanvasBgData(new InfiniCanvasBackgroundData(null, 0, 0L, null));
            }
            InfiniCanvasBackgroundData canvasBgData = interfaceC741680SwN.getData().getCanvasBgData();
            if (canvasBgData != null) {
                InfiniCanvasBackground.Companion.getClass();
                canvasBgData.setList(CollectionsKt__CollectionsKt.mutableListOf(C761350Tn0.LIZ(i, "social_text_bg_color")));
                canvasBgData.setActionTime(System.currentTimeMillis());
                Iterator<InterfaceC732090Sgu> it = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
                while (it.hasNext()) {
                    it.next().LJJ(i, null);
                }
                if (!Intrinsics.areEqual(interfaceC741680SwN, interfaceC741680SwNR5)) {
                    infiniWindowsPreviewApi.uN0(interfaceC741680SwN, "social_text_bg_refresh");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZ(ObjectContainer diContainer, LifecycleOwner lifecycleOwner, Function0<Unit> callback) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        C0SZ4 infoStickerApi;
        MutableLiveData mutableLiveDataAI0;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) ((InterfaceC419010GOi) objLJII).B41(InterfaceC730710Seg.class);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (infoStickerApi = interfaceC737140Sp3Hf0.getInfoStickerApi()) != null && (mutableLiveDataAI0 = infoStickerApi.AI0()) != null) {
            mutableLiveDataAI0.observe(lifecycleOwner, new C849203Dj(new ALambdaS902S0100000_18(callback, (Function0<Unit>) 772)));
        }
    }
}
