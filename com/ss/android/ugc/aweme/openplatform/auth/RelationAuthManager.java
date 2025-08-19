package com.ss.android.ugc.aweme.openplatform.auth;

import X.C05GJ;
import X.C20847216bD;
import X.InterfaceC20610815eB;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RelationAuthManager {
    public static final Lazy<RelationAuthManager> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS349S0000000_51.get$arr$(207));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(780));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(779));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RelationAuthType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RelationAuthType[] $VALUES;
        public static final RelationAuthType Test;
        public final String authKey = "test";
        public final InterfaceC20610815eB service;

        public static EnumEntries<RelationAuthType> getEntries() {
            return $ENTRIES;
        }

        public final String getAuthKey() {
            return this.authKey;
        }

        public final InterfaceC20610815eB getService() {
            return this.service;
        }

        public static RelationAuthType[] values() {
            return (RelationAuthType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.05GJ] */
        static {
            RelationAuthType relationAuthType = new RelationAuthType(new InterfaceC20610815eB() { // from class: X.05GJ
                @Override // X.InterfaceC20610815eB
                public final void onPause() {
                }

                @Override // X.InterfaceC20610815eB
                public final void onResume() {
                }

                @Override // X.InterfaceC20610815eB
                public final View LIZ(Context context, C20847416bF request, C20610715eA listener) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    TextView textView = new TextView(context);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clientKey=");
                    sb.append(request.LIZ);
                    sb.append(" \n scopes=");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(request.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    sb.append(" \nauthId=");
                    sb.append(request.LIZJ);
                    sb.append(" \nschema=");
                    sb.append(request.LJ);
                    textView.setText(StringBuilderCache.release(sb));
                    Float fValueOf = Float.valueOf(40.0f);
                    Intrinsics.checkNotNullParameter(fValueOf, "<this>");
                    textView.setTextSize(fValueOf.floatValue() / (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi / BalanceExecutionNormalLow.ID));
                    linearLayout.addView(textView);
                    Button button = new Button(context);
                    button.setText("失败");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(listener, 15));
                    linearLayout.addView(button);
                    Button button2 = new Button(context);
                    button2.setText("确认");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(listener, 14));
                    linearLayout.addView(button2);
                    Button button3 = new Button(context);
                    button3.setText("取消");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS40S0100000_2(listener, 13));
                    linearLayout.addView(button3);
                    EditText editText = new EditText(context);
                    editText.setHint("测试输入框");
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    linearLayout.addView(editText, layoutParams);
                    return linearLayout;
                }
            });
            Test = relationAuthType;
            RelationAuthType[] relationAuthTypeArr = {relationAuthType};
            $VALUES = relationAuthTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(relationAuthTypeArr);
        }

        public RelationAuthType(C05GJ c05gj) {
            this.service = c05gj;
        }

        public static RelationAuthType valueOf(String str) {
            return (RelationAuthType) Enum.valueOf(RelationAuthType.class, str);
        }
    }

    public RelationAuthManager() {
        for (RelationAuthType relationAuthType : RelationAuthType.values()) {
            ((HashMap) this.LIZ.getValue()).put(relationAuthType.getAuthKey(), relationAuthType.getService());
        }
    }

    public final InterfaceC20610815eB LIZ(String key, String containerType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        if (!Intrinsics.areEqual(containerType, "h5") && !Intrinsics.areEqual(containerType, "lynx")) {
            return (InterfaceC20610815eB) ((HashMap) this.LIZ.getValue()).get(key);
        }
        return new C20847216bD();
    }
}
