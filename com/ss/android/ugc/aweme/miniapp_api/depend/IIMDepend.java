package com.ss.android.ugc.aweme.miniapp_api.depend;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IIMDepend {

    public static final class DefaultImpls {
    }

    public interface ImSendMessageCallBack {
        void onSendMessage(IMResponse iMResponse);
    }

    String getSkinMode();

    void joinGroup(boolean z, String str, String str2, String str3, boolean z2, Function3<? super Integer, ? super String, ? super String, Unit> function3);

    void loadRecentContact(Function1<? super List<? extends Object>, Unit> function1, Function1<? super Throwable, Unit> function12);

    void sendImGameInvite(JSONObject jSONObject, ImSendMessageCallBack imSendMessageCallBack, String str);

    void sendImMessage(int i, String str, String str2, int i2, String str3, Map<String, String> map, ImSendMessageCallBack imSendMessageCallBack);

    void sendImMessage(Activity activity, String str, String str2, List<? extends Object> list, GlobalMicroAppParams.MicroShareInfo microShareInfo, ITipParams iTipParams, OnMicroShareEventListener onMicroShareEventListener);

    void showImSnackBar(Context context, List<? extends Object> list, ITipParams iTipParams, Bundle bundle, SharePackage sharePackage);

    /* loaded from: classes38.dex */
    public static final class IMResponse {
        public static final Companion Companion = new Companion();
        public long check;
        public String checkMsg;
        public int code;
        public int codeLogger;
        public int status;
        public String statusMsg;

        public static final class Companion {
        }

        public final long getCheck() {
            return this.check;
        }

        public final String getCheckMsg() {
            return this.checkMsg;
        }

        public final int getCode() {
            return this.code;
        }

        public final int getCodeLogger() {
            return this.codeLogger;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMResponse(code=");
            sb.append(this.code);
            sb.append(", status=");
            sb.append(this.status);
            sb.append(", statusMsg=");
            sb.append(this.statusMsg);
            sb.append(", check=");
            sb.append(this.check);
            sb.append(", checkMsg=");
            sb.append(this.checkMsg);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setCheck(long j) {
            this.check = j;
        }

        public final void setCheckMsg(String str) {
            this.checkMsg = str;
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final void setCodeLogger(int i) {
            this.codeLogger = i;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public final void setStatusMsg(String str) {
            this.statusMsg = str;
        }
    }
}
