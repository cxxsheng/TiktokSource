package com.ss.android.ugc.aweme.comment.lynx.evaluation;

import X.C1056170dTw;
import X.C779370Uay;
import android.content.Context;
import android.view.View;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LynxCommentEvaluationCard extends LynxUI<C1056170dTw> {
    public static final Lazy<Set<String>> b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(188));
    public Set<String> a;

    /* JADX WARN: Removed duplicated region for block: B:107:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032d  */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPropsUpdated() {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.lynx.evaluation.LynxCommentEvaluationCard.onPropsUpdated():void");
    }

    public LynxCommentEvaluationCard(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "config")
    public final void setConfig(ReadableMap readableMap) {
        ((C1056170dTw) this.mView).setConfig$aweme_comment_release(readableMap);
    }

    @LynxProp(name = "data")
    public final void setData(ReadableMap readableMap) {
        ((C1056170dTw) this.mView).setData$aweme_comment_release(readableMap);
    }

    @LynxProp(name = "theme")
    public final void setTheme(int i) {
        ((C1056170dTw) this.mView).setTheme$aweme_comment_release(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.a = setKeySet;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        C1056170dTw c1056170dTw = new C1056170dTw(context);
        c1056170dTw.setEventChangeListener$aweme_comment_release(new ALambdaS951S0100000_14(this, 58));
        return c1056170dTw;
    }

    @LynxUIMethod
    public final void cleanData(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1056170dTw c1056170dTw = (C1056170dTw) this.mView;
        PortraitEvaluationKeyboardFragmentPanel portraitEvaluationKeyboardFragmentPanel = c1056170dTw.g;
        if (portraitEvaluationKeyboardFragmentPanel != null) {
            portraitEvaluationKeyboardFragmentPanel.setInputContent(null);
        }
        ICommentInputManager iCommentInputManager = c1056170dTw.f;
        if (iCommentInputManager != null) {
            iCommentInputManager.LJ();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("message", "success");
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void fetchData(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("message", "success");
        javaOnlyMap.put("data", C779370Uay.LIZ(((C1056170dTw) this.mView).getContent$aweme_comment_release()));
        callback.invoke(0, javaOnlyMap);
    }
}
