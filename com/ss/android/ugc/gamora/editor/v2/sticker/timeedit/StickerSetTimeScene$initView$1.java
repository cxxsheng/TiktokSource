package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit;

import X.C0SWV;
import X.C706770RhA;
import X.C732880SiB;
import X.C733500SjB;
import X.C733510SjC;
import X.C733520SjD;
import X.C733530SjE;
import X.InterfaceC736130SnQ;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class StickerSetTimeScene$initView$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public StickerSetTimeScene$initView$1(Object obj) {
        super(1, obj, StickerSetTimeScene.class, "quit", "quit(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        StickerSetTimeScene stickerSetTimeScene = (StickerSetTimeScene) this.receiver;
        InterfaceC736130SnQ interfaceC736130SnQBd = stickerSetTimeScene.LLJJL().Bd();
        if (interfaceC736130SnQBd != null) {
            interfaceC736130SnQBd.LIZ(false);
        }
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(stickerSetTimeScene);
        stickerSetTimeScene.LLJJL().Ld(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityLJ.getResources(), R.color.__res_0x7f061be3), C706770RhA.LJIILIIL(fragmentActivityLJ), ((int) UIUtils.dip2Px(SceneExtensionsKt.LJ(stickerSetTimeScene), 210.0f)) + 84 + 16, stickerSetTimeScene.LLJLLL() - ((int) UIUtils.dip2Px(fragmentActivityLJ, 36.0f)), AVScreenAdaptPresenter.LIZ.LIZLLL());
        stickerSetTimeScene.LLJJL().Kd(IPreviewApiDelegate.GestureStatus.NORMAL);
        stickerSetTimeScene.LLJLIL().LJJJLIIL();
        if (!z) {
            EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) stickerSetTimeScene.i.getValue(stickerSetTimeScene, StickerSetTimeScene.s[4]);
            C732880SiB c732880SiB = stickerSetTimeScene.o;
            BaseSticker baseSticker = null;
            if (c732880SiB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeEditListener");
                c732880SiB = null;
            }
            C0SWV<?> c0swv = c732880SiB.LJFF;
            if (c0swv instanceof C733530SjE) {
                baseSticker = ((C733530SjE) c0swv).a;
            } else if (c0swv instanceof C733520SjD) {
                baseSticker = ((C733520SjD) c0swv).a;
            } else if (c0swv instanceof C733510SjC) {
                baseSticker = ((C733510SjC) c0swv).a;
            } else if (c0swv instanceof C733500SjB) {
                baseSticker = ((C733500SjB) c0swv).a;
            }
            editStickerAdaptApi.onStickerEvent(baseSticker, stickerSetTimeScene.LLJJIJIIJIL().LIZ.invoke(), EditStickerAdaptApi.StickerEventType.SET_TIME);
        }
        ((StickerTimeEditViewModel) stickerSetTimeScene.p.getValue()).Yk1(z);
    }
}
