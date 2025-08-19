package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C1379050lsi;
import X.C1379300lt7;
import X.C1379920lu7;
import X.C1380040luJ;
import X.C1380200luZ;
import X.InterfaceC1379990luE;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<String, C1379920lu7> {
    public StickerPanelUIComponent$sceneActions$1$11(Object obj) {
        super(1, obj, StickerPanelUIComponent.class, "provideInfoStickerListUIAction", "provideInfoStickerListUIAction(Ljava/lang/String;)Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/ui/list_action/InfoStickerListAction;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1379920lu7 invoke(final String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.getClass();
        return new C1379920lu7(new ALambdaS966S0100000_29(stickerPanelUIComponent, 69), new Function4<C1379050lsi, Integer, Integer, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(C1379050lsi c1379050lsi, Integer num, Integer num2, Function0<? extends Unit> function0) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Function0<? extends Unit> onStartLoad = function0;
                Intrinsics.checkNotNullParameter(onStartLoad, "onStartLoad");
                StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                String str = p0;
                KProperty<Object>[] kPropertyArr = StickerPanelUIComponent.z;
                stickerPanelUIComponent2.I0(str, c1379050lsi, iIntValue, iIntValue2, false, onStartLoad, null);
                return Unit.INSTANCE;
            }
        }, new Function3<C1379050lsi, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C1379050lsi c1379050lsi, Integer num, Integer num2) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                String str = p0;
                KProperty<Object>[] kPropertyArr = StickerPanelUIComponent.z;
                stickerPanelUIComponent2.I0(str, c1379050lsi, iIntValue, iIntValue2, false, null, null);
                return Unit.INSTANCE;
            }
        }, new StickerPanelUIComponent$provideInfoStickerListUIAction$1(stickerPanelUIComponent), new Function4<C1379050lsi, Integer, Integer, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(C1379050lsi c1379050lsi, Integer num, Integer num2, Function0<? extends Unit> function0) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Function0<? extends Unit> onLoadEnd = function0;
                Intrinsics.checkNotNullParameter(onLoadEnd, "onLoadEnd");
                stickerPanelUIComponent.I0(p0, c1379050lsi, iIntValue, iIntValue2, true, null, onLoadEnd);
                return Unit.INSTANCE;
            }
        }, new ALambdaS913S0100000_29(stickerPanelUIComponent, 1034), new Function6<C1379050lsi, Effect, C1380200luZ, String, Integer, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$7
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(C1379050lsi c1379050lsi, Effect effect, C1380200luZ c1380200luZ, String str, Integer num, Function0<? extends Unit> function0) {
                String str2;
                String string;
                C1379050lsi c1379050lsi2 = c1379050lsi;
                Effect effect2 = effect;
                C1380200luZ contentModel = c1380200luZ;
                String type = str;
                int iIntValue = num.intValue();
                Function0<? extends Unit> cb = function0;
                Intrinsics.checkNotNullParameter(effect2, "effect");
                Intrinsics.checkNotNullParameter(contentModel, "contentModel");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(cb, "cb");
                StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                InterfaceC1379990luE interfaceC1379990luES0 = stickerPanelUIComponent2.s0();
                if (c1379050lsi2 == null || (str2 = c1379050lsi2.LIZIZ) == null) {
                    str2 = "表情";
                }
                int i = iIntValue + 1;
                String id = effect2.getId();
                if (c1379050lsi2 == null || (string = Long.valueOf(c1379050lsi2.LIZ).toString()) == null) {
                    string = "";
                }
                interfaceC1379990luES0.G00(str2, type, "other", i, false, id, string, null, false);
                stickerPanelUIComponent2.B0().MY0(c1379050lsi2, stickerPanelUIComponent2.d, type, effect2, contentModel, iIntValue, new StickerPanelUIComponent$chooseFunctionSticker$1(stickerPanelUIComponent2, contentModel, cb, effect2));
                return Unit.INSTANCE;
            }
        }, new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                int iIntValue = num.intValue();
                String tabName = str;
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                stickerPanelUIComponent.s0().R20(iIntValue, tabName, p0);
                return Unit.INSTANCE;
            }
        }, (StickerPanelUIComponent$provideInfoStickerListUIAction$9) new Function4<Boolean, String, Long, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$9
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Long l, String str2) {
                boolean zBooleanValue = bool.booleanValue();
                String iconUrl = str;
                long jLongValue = l.longValue();
                String errorMsg = str2;
                Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C1379300lt7.LIZLLL(Long.valueOf(jLongValue), zBooleanValue, iconUrl, errorMsg);
                return Unit.INSTANCE;
            }
        }, new ALambdaS913S0100000_29(stickerPanelUIComponent, 1033), new Function6<Boolean, C1379050lsi, C1380200luZ, Integer, String, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideInfoStickerListUIAction$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, C1379050lsi c1379050lsi, C1380200luZ c1380200luZ, Integer num, String str, Function0<? extends Unit> function0) {
                C1380200luZ contentModel = c1380200luZ;
                int iIntValue = num.intValue();
                String iconUrl = str;
                Function0<? extends Unit> callBack = function0;
                Intrinsics.checkNotNullParameter(contentModel, "contentModel");
                Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                boolean z = stickerPanelUIComponent2.d;
                stickerPanelUIComponent2.B0().vw0(bool.booleanValue(), c1379050lsi, z, contentModel, iIntValue, iconUrl, new C1380040luJ(contentModel, callBack, stickerPanelUIComponent2));
                return Unit.INSTANCE;
            }
        });
    }
}
