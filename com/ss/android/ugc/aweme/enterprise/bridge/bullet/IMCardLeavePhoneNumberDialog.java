package com.ss.android.ugc.aweme.enterprise.bridge.bullet;

import X.C1030990cpK;
import X.InterfaceC537170KvI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class IMCardLeavePhoneNumberDialog extends AppCompatDialog {
    public final Map<String, String> apiFieldMap;
    public final InterfaceC537170KvI iReturn;
    public final String toUid;

    private final String getPhoneNumber() {
        String string;
        Editable text = ((AppCompatEditText) findViewById(R.id.hx0)).getText();
        if (text != null && (string = text.toString()) != null) {
            return StringsKt__StringsKt.trim((CharSequence) string).toString();
        }
        return null;
    }

    private final boolean isPhoneNumberValid() {
        String phoneNumber = getPhoneNumber();
        if (phoneNumber == null || phoneNumber.length() != 11) {
            return false;
        }
        return true;
    }

    public final void checkPhoneNumberValid() {
        if (isPhoneNumberValid()) {
            String phoneNumber = getPhoneNumber();
            if (phoneNumber == null) {
                phoneNumber = "";
            }
            String strLIZ = C1030990cpK.LIZ("manually", phoneNumber, null, null, null, 28);
            String str = this.toUid;
            Map<String, String> map = this.apiFieldMap;
            if (phoneNumber.length() == 11) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = phoneNumber.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("****");
                String strSubstring2 = phoneNumber.substring(7, 11);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                phoneNumber = StringBuilderCache.release(sb);
                Intrinsics.checkNotNull(phoneNumber);
            }
            C1030990cpK.LIZIZ(str, map, strLIZ, phoneNumber, this.iReturn);
            dismiss();
            return;
        }
        ((TextView) findViewById(R.id._198_res_0x7f0ab76f)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f06103a));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0fad);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_cancel), new ACListenerS40S0100000_2(this, 1966));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_confirm), new ACListenerS40S0100000_2(this, 1967));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCardLeavePhoneNumberDialog(Context context, String toUid, Map<String, String> apiFieldMap, InterfaceC537170KvI iReturn) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        Intrinsics.checkNotNullParameter(apiFieldMap, "apiFieldMap");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.toUid = toUid;
        this.apiFieldMap = apiFieldMap;
        this.iReturn = iReturn;
    }
}
