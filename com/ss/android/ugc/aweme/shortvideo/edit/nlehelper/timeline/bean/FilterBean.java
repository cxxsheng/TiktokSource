package com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FilterBean {
    public final JSONObject LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type NOTHING;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type();
            NOTHING = type;
            Type[] typeArr = {type};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }
    }

    public FilterBean(JSONObject jSONObject) {
        this.LIZ = jSONObject;
        Type type = Type.NOTHING;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[0-9]{1,}");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(next).matches()) {
                        this.LIZ = jSONObject.optJSONObject(next);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.be.FilterBean", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
                }
            }
        }
        JSONObject jSONObject2 = this.LIZ;
        if (jSONObject2 != null) {
            long j = 1000;
            this.LIZIZ = jSONObject2.optLong("StartTime") / j;
            long jOptLong = jSONObject2.optLong("EndTime");
            this.LIZJ = jOptLong != -2 ? jOptLong / j : jOptLong;
        }
    }
}
