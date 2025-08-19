package com.ss.android.ugc.aweme.sticker.text2.audio;

import X.C1FGX;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732900SiD;
import X.InterfaceC734300SkT;
import X.InterfaceC734580Skv;
import X.InterfaceC737250SpE;
import X.InterfaceC738070SqY;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class TextAudioTrackComponent extends LogicComponent<InterfaceC734300SkT> implements InterfaceC734300SkT, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final TextAudioTrackComponent d;
    public final C680160QfL e;
    public final String f;

    @Override // X.InterfaceC734300SkT
    public final void l70(TextStickerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextAudioTrackComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextAudioTrackComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public TextAudioTrackComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 268));
        this.d = this;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.f = "TextAudioTrackComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC734300SkT
    public final void jS(InterfaceC734580Skv interfaceC734580Skv) {
        C1FGX c1fgxLIZJ;
        String str;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        BaseSticker baseSticker;
        if (interfaceC734580Skv == 0 || (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) == null || !c1fgxLIZJ.getHasReadTextAudio()) {
            return;
        }
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = g;
        String creationId = ((IEditPageEventsDelegate) c680150QfK.getValue(this, kPropertyArr[0])).LIZLLL().getShortVideoContext().getEditContextModel().getCreationId();
        if (creationId != null && creationId.length() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flash_mob_cache_view", 1).storeBoolean(creationId, false);
        }
        InterfaceC737250SpE interfaceC737250SpE = (InterfaceC737250SpE) this.e.getValue(this, kPropertyArr[1]);
        if (interfaceC737250SpE != null) {
            interfaceC737250SpE.l20(interfaceC734580Skv);
        }
        InterfaceC732900SiD editor = ((IEditPageEventsDelegate) this.b.getValue(this, kPropertyArr[0])).getEditor();
        String nleAudioTrackUuid = c1fgxLIZJ.getNleAudioTrackUuid();
        String audioTrackFilePath = c1fgxLIZJ.getAudioTrackFilePath();
        if ((interfaceC734580Skv instanceof BaseSticker) && (baseSticker = (BaseSticker) interfaceC734580Skv) != null) {
            str = baseSticker.j;
        } else {
            str = null;
        }
        editor.LJJLIIIJJIZ(nleAudioTrackUuid, audioTrackFilePath, str);
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.c.getValue();
        if (editStickerAdaptApi == null || (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) == null || (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) == null || !interfaceC738070SqYLJIIIIZZ.LIZIZ()) {
            ((IEditPageEventsDelegate) this.b.getValue(this, kPropertyArr[0])).getEditor().LIZ(100);
        }
        c1fgxLIZJ.setHasReadTextAudio(false);
        c1fgxLIZJ.setAudioText(null);
        c1fgxLIZJ.setAudioTrackIndex(-1);
        c1fgxLIZJ.setNleAudioTrackUuid("");
        c1fgxLIZJ.setAudioTrackFilePath(null);
        ThreadExtensionKt.LIZIZ(new ALambdaS848S0100000_17(c1fgxLIZJ, 269));
    }
}
