package com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown;

import android.view.View;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxDetailEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECAIMarkdownLynxUI$markdown$2$1 extends FunctionReferenceImpl implements Function3<View, String, Map<String, ? extends String>, Unit> {
    public ECAIMarkdownLynxUI$markdown$2$1(Object obj) {
        super(3, obj, ECAIMarkdownLynxUI.class, "onClickLink", "onClickLink(Landroid/view/View;Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(View view, String str, Map<String, ? extends String> map) {
        invoke2(view, str, (Map<String, String>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0, String p1, Map<String, String> p2) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ECAIMarkdownLynxUI eCAIMarkdownLynxUI = (ECAIMarkdownLynxUI) this.receiver;
        if (eCAIMarkdownLynxUI.a) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(eCAIMarkdownLynxUI.getSign(), "clicklink");
            String str = "link";
            lynxDetailEvent.addDetail("link", p1);
            String str2 = p2.get("type");
            if (str2 != null) {
                str = str2;
            }
            lynxDetailEvent.addDetail("type", str);
            String str3 = p2.get(MiPushMessage.KEY_CONTENT);
            if (str3 == null) {
                str3 = "";
            }
            lynxDetailEvent.addDetail(MiPushMessage.KEY_CONTENT, str3);
            LynxContext lynxContext = eCAIMarkdownLynxUI.getLynxContext();
            if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                eventEmitter.sendCustomEvent(lynxDetailEvent);
            }
        }
    }
}
