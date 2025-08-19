package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.LinkedHashMap;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class j1 {
    public String a;
    public m b;

    public j1(String str) {
        this.a = str;
        this.b = new m(str);
        i.c().a(this.a, this.b);
    }

    public void a(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReport. TAG: ");
        sb.append(this.a);
        sb.append(", TYPE: ");
        sb.append(i);
        y.d("hmsSdk", StringBuilderCache.release(sb));
        i1.a().a(this.a, i);
    }

    public void a(int i, String str, LinkedHashMap<String, String> linkedHashMap) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent. TAG: ");
        sb.append(this.a);
        sb.append(", TYPE: ");
        sb.append(i);
        sb.append(", eventId : ");
        sb.append(str);
        y.d("hmsSdk", StringBuilderCache.release(sb));
        if (s0.a(str) || !c(i)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onEvent() parameters check fail. Nothing will be recorded.TAG: ");
            sb2.append(this.a);
            sb2.append(", TYPE: ");
            sb2.append(i);
            y.e("hmsSdk", StringBuilderCache.release(sb2));
            return;
        }
        if (!s0.a(linkedHashMap)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onEvent() parameter mapValue will be cleared.TAG: ");
            sb3.append(this.a);
            sb3.append(", TYPE: ");
            sb3.append(i);
            y.e("hmsSdk", StringBuilderCache.release(sb3));
            linkedHashMap = null;
        }
        i1.a().a(this.a, i, str, linkedHashMap);
    }

    public void a(Context context, String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent(context). TAG: ");
        sb.append(this.a);
        sb.append(", eventId : ");
        sb.append(str);
        y.d("hmsSdk", StringBuilderCache.release(sb));
        if (context == null) {
            y.e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (s0.a(str) || !c(0)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onEvent() parameters check fail. Nothing will be recorded.TAG: ");
            sb2.append(this.a);
            y.e("hmsSdk", StringBuilderCache.release(sb2));
            return;
        }
        if (!s0.a("value", str2, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onEvent() parameter VALUE is overlong, content will be cleared.TAG: ");
            sb3.append(this.a);
            y.e("hmsSdk", StringBuilderCache.release(sb3));
            str2 = "";
        }
        i1.a().a(this.a, context, str, str2);
    }

    public void a(k kVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : ");
        sb.append(this.a);
        y.c("hmsSdk", StringBuilderCache.release(sb));
        if (kVar != null) {
            this.b.a(kVar);
        } else {
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.b.a((k) null);
        }
    }

    public final k b(int i) {
        if (i == 0) {
            return this.b.c();
        }
        if (i == 1) {
            return this.b.b();
        }
        if (i == 2) {
            return this.b.d();
        }
        if (i != 3) {
            return null;
        }
        return this.b.a();
    }

    public void b(k kVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: ");
        sb.append(this.a);
        y.c("hmsSdk", StringBuilderCache.release(sb));
        if (kVar != null) {
            this.b.b(kVar);
        } else {
            this.b.b(null);
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public final boolean c(int i) {
        String strRelease;
        if (i != 2) {
            k kVarB = b(i);
            if (kVarB != null && !TextUtils.isEmpty(kVarB.h())) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyURL(): URL check failed. type: ");
            sb.append(i);
            strRelease = StringBuilderCache.release(sb);
        } else {
            if ("_default_config_tag".equals(this.a)) {
                return true;
            }
            strRelease = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        y.e("hmsSdk", strRelease);
        return false;
    }
}
