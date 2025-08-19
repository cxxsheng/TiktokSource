package com.ss.android.ugc.aweme.player.sdk.api;

import X.InterfaceC20072113Yu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SubTitle {
    public final C0340SubTitle LIZ;
    public final InterfaceC20072113Yu LIZIZ;
    public final long LIZJ;

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.SubTitle$SubTitle, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0340SubTitle {
        public final List<SubTitleInfo> list;

        private Object[] getObjects() {
            return new Object[]{this.list};
        }

        public final C0340SubTitle copy(List<SubTitleInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new C0340SubTitle(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0340SubTitle) {
                return CheckNpe.checkEqual(((C0340SubTitle) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SubTitle$SubTitle:%s", getObjects());
        }

        public final List<SubTitleInfo> getList() {
            return this.list;
        }

        public final JSONObject toJSONObject() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = this.list.iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObject2 = ((SubTitleInfo) it.next()).toJSONObject();
                    if (jSONObject2 != null) {
                        jSONArray.put(jSONObject2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.api.sub30", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            jSONObject.put("list", jSONArray);
            return jSONObject;
        }

        public C0340SubTitle(List<SubTitleInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class SubTitleInfo {
        public final long expireTime;
        public final String format;
        public final long id;
        public final String language;
        public final long languageId;
        public final long subId;
        public final String url;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.id), this.language, Long.valueOf(this.languageId), this.url, Long.valueOf(this.expireTime), this.format, Long.valueOf(this.subId)};
        }

        public final SubTitleInfo copy(long j, String language, long j2, String url, long j3, String format, long j4) {
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(format, "format");
            return new SubTitleInfo(j, language, j2, url, j3, format, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SubTitleInfo) {
                return CheckNpe.checkEqual(((SubTitleInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SubTitle$SubTitleInfo:%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getExpireTime() {
            return this.expireTime;
        }

        public final String getFormat() {
            return this.format;
        }

        public final long getId() {
            return this.id;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final long getLanguageId() {
            return this.languageId;
        }

        public final long getSubId() {
            return this.subId;
        }

        public final String getUrl() {
            return this.url;
        }

        public final JSONObject toJSONObject() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.id).put("language", this.language).put("language_id", this.languageId).put("url", this.url).put("expire", this.expireTime).put("format", this.format).put("sub_id", this.subId);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.api.sub15", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }

        public SubTitleInfo(long j, String language, long j2, String url, long j3, String format, long j4) {
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(format, "format");
            this.id = j;
            this.language = language;
            this.languageId = j2;
            this.url = url;
            this.expireTime = j3;
            this.format = format;
            this.subId = j4;
        }
    }

    public SubTitle(C0340SubTitle c0340SubTitle, InterfaceC20072113Yu interfaceC20072113Yu, long j) {
        this.LIZ = c0340SubTitle;
        this.LIZIZ = interfaceC20072113Yu;
        this.LIZJ = j;
    }
}
