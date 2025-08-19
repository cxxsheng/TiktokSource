package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_fail_dialog_show_style_config")
/* loaded from: classes11.dex */
public final class PublishFailDialogShowStyleConfig {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(332));

    public static final class Config {

        @SerializedName("styles")
        public final List<ErrorCodeStyle> styles;

        public final Config copy(List<ErrorCodeStyle> list) {
            return new Config(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Config) && Intrinsics.areEqual(this.styles, ((Config) obj).styles);
        }

        public int hashCode() {
            List<ErrorCodeStyle> list = this.styles;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(styles=");
            sb.append(this.styles);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<ErrorCodeStyle> getStyles() {
            return this.styles;
        }

        public Config() {
            this(null);
        }

        public Config(List<ErrorCodeStyle> list) {
            this.styles = list;
        }
    }

    public static final class ErrorCodeStyle {

        @SerializedName("content_types")
        public final String contentTypes;
        public transient Set<String> contentTypesSet;

        @SerializedName("error_codes")
        public final String errorCodes;
        public transient Set<String> errorCodesSet;

        @SerializedName("jump_title")
        public final String jumpTitle;

        @SerializedName("jump_url")
        public final String jumpUrl;

        @SerializedName("subtitle")
        public final String subtitle;

        @SerializedName("support_app_restart")
        public final boolean supportAppRestart;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        @Deprecated(message = "用errorCodesSet")
        public static /* synthetic */ void getErrorCodes$annotations() {
        }

        public final ErrorCodeStyle copy(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
            return new ErrorCodeStyle(str, str2, str3, str4, str5, str6, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorCodeStyle)) {
                return false;
            }
            ErrorCodeStyle errorCodeStyle = (ErrorCodeStyle) obj;
            return Intrinsics.areEqual(this.errorCodes, errorCodeStyle.errorCodes) && Intrinsics.areEqual(this.contentTypes, errorCodeStyle.contentTypes) && Intrinsics.areEqual(this.title, errorCodeStyle.title) && Intrinsics.areEqual(this.subtitle, errorCodeStyle.subtitle) && Intrinsics.areEqual(this.jumpTitle, errorCodeStyle.jumpTitle) && Intrinsics.areEqual(this.jumpUrl, errorCodeStyle.jumpUrl) && this.supportAppRestart == errorCodeStyle.supportAppRestart;
        }

        public int hashCode() {
            String str = this.errorCodes;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.contentTypes;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.jumpTitle;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.jumpUrl;
            return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.supportAppRestart ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ErrorCodeStyle(errorCodes=");
            sb.append(this.errorCodes);
            sb.append(", contentTypes=");
            sb.append(this.contentTypes);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", subtitle=");
            sb.append(this.subtitle);
            sb.append(", jumpTitle=");
            sb.append(this.jumpTitle);
            sb.append(", jumpUrl=");
            sb.append(this.jumpUrl);
            sb.append(", supportAppRestart=");
            sb.append(this.supportAppRestart);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getContentTypes() {
            return this.contentTypes;
        }

        public final String getErrorCodes() {
            return this.errorCodes;
        }

        public final String getJumpTitle() {
            return this.jumpTitle;
        }

        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final boolean getSupportAppRestart() {
            return this.supportAppRestart;
        }

        public final String getTitle() {
            return this.title;
        }

        public ErrorCodeStyle() {
            this(null, null, null, null, null, null, false);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[Catch: all -> 0x00c8, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0015, B:7:0x001b, B:9:0x001f, B:11:0x002e, B:12:0x0037, B:14:0x003d, B:16:0x004a, B:17:0x004e, B:19:0x0054, B:34:0x0099, B:20:0x0056, B:22:0x005e, B:24:0x0066, B:26:0x006a, B:28:0x0079, B:29:0x0082, B:31:0x0088, B:33:0x0095, B:35:0x009e, B:37:0x00a4, B:43:0x00bd, B:38:0x00a6, B:40:0x00ae, B:42:0x00b6), top: B:52:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00bd A[Catch: all -> 0x00c8, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0015, B:7:0x001b, B:9:0x001f, B:11:0x002e, B:12:0x0037, B:14:0x003d, B:16:0x004a, B:17:0x004e, B:19:0x0054, B:34:0x0099, B:20:0x0056, B:22:0x005e, B:24:0x0066, B:26:0x006a, B:28:0x0079, B:29:0x0082, B:31:0x0088, B:33:0x0095, B:35:0x009e, B:37:0x00a4, B:43:0x00bd, B:38:0x00a6, B:40:0x00ae, B:42:0x00b6), top: B:52:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized boolean isMatch(java.lang.String r12, java.lang.String r13) {
            /*
                r11 = this;
                monitor-enter(r11)
                java.lang.String r0 = "errorCode"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)     // Catch: java.lang.Throwable -> Lc8
                java.lang.String r0 = "contentType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)     // Catch: java.lang.Throwable -> Lc8
                java.util.Set<java.lang.String> r0 = r11.errorCodesSet     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc8
                r4 = 1
                r7 = 0
                if (r0 == 0) goto L56
                boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r12)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto L56
                java.lang.String r5 = r11.errorCodes     // Catch: java.lang.Throwable -> Lc8
                if (r5 == 0) goto L99
                java.lang.String r0 = ","
                java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Lc8
                r9 = 6
                r10 = 0
                r8 = r7
                java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto L99
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc8
                r3.<init>()     // Catch: java.lang.Throwable -> Lc8
                java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lc8
            L37:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto L4e
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lc8
                r0 = r1
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lc8
                int r0 = r0.length()     // Catch: java.lang.Throwable -> Lc8
                if (r0 <= 0) goto L37
                r3.add(r1)     // Catch: java.lang.Throwable -> Lc8
                goto L37
            L4e:
                java.util.HashSet r0 = kotlin.collections.CollectionsKt.toHashSet(r3)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto L99
            L54:
                r11.errorCodesSet = r0     // Catch: java.lang.Throwable -> Lc8
            L56:
                java.util.Set<java.lang.String> r0 = r11.contentTypesSet     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto La6
                java.lang.String r0 = r11.contentTypes     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto La6
                java.lang.String r5 = r11.contentTypes     // Catch: java.lang.Throwable -> Lc8
                if (r5 == 0) goto Lbd
                java.lang.String r0 = ","
                java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Lc8
                r9 = 6
                r10 = 0
                r8 = r7
                java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto Lbd
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc8
                r3.<init>()     // Catch: java.lang.Throwable -> Lc8
                java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lc8
            L82:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto L9e
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lc8
                r0 = r1
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lc8
                int r0 = r0.length()     // Catch: java.lang.Throwable -> Lc8
                if (r0 <= 0) goto L82
                r3.add(r1)     // Catch: java.lang.Throwable -> Lc8
                goto L82
            L99:
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()     // Catch: java.lang.Throwable -> Lc8
                goto L54
            L9e:
                java.util.HashSet r0 = kotlin.collections.CollectionsKt.toHashSet(r3)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto Lbd
            La4:
                r11.contentTypesSet = r0     // Catch: java.lang.Throwable -> Lc8
            La6:
                java.util.Set<java.lang.String> r0 = r11.errorCodesSet     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = r0.contains(r12)     // Catch: java.lang.Throwable -> Lc8
                if (r0 == 0) goto Lc5
                java.util.Set<java.lang.String> r0 = r11.contentTypesSet     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc8
                if (r0 != 0) goto Lc6
                java.util.Set<java.lang.String> r0 = r11.contentTypesSet     // Catch: java.lang.Throwable -> Lc8
                boolean r0 = r0.contains(r13)     // Catch: java.lang.Throwable -> Lc8
                goto Lc2
            Lbd:
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()     // Catch: java.lang.Throwable -> Lc8
                goto La4
            Lc2:
                if (r0 == 0) goto Lc5
                goto Lc6
            Lc5:
                r4 = 0
            Lc6:
                monitor-exit(r11)
                return r4
            Lc8:
                r0 = move-exception
                monitor-exit(r11)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.PublishFailDialogShowStyleConfig.ErrorCodeStyle.isMatch(java.lang.String, java.lang.String):boolean");
        }

        public ErrorCodeStyle(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
            this.errorCodes = str;
            this.contentTypes = str2;
            this.title = str3;
            this.subtitle = str4;
            this.jumpTitle = str5;
            this.jumpUrl = str6;
            this.supportAppRestart = z;
            this.errorCodesSet = SetsKt__SetsKt.emptySet();
            this.contentTypesSet = SetsKt__SetsKt.emptySet();
        }
    }
}
