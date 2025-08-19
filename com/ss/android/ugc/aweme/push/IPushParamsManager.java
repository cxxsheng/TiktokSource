package com.ss.android.ugc.aweme.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.im.DefaultPushType;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface IPushParamsManager {
    void LIZ(FragmentActivity fragmentActivity);

    Params LIZIZ(Context context);

    void LIZJ(Context context, Params params);

    Intent LIZLLL(Context context, Intent intent);

    Integer LJ(FragmentActivity fragmentActivity);

    SmartRoute LJFF(SmartRoute smartRoute, Context context);

    /* loaded from: classes42.dex */
    public static final class Params implements Serializable {
        public final String gdLabel;
        public boolean isFromMultiAccountPush;
        public boolean isFromPush;
        public final String originUri;
        public PushType pushType;
        public String scene;

        public final Params copy(String str, String str2, boolean z, boolean z2, PushType pushType, String str3) {
            Intrinsics.checkNotNullParameter(pushType, "pushType");
            return new Params(str, str2, z, z2, pushType, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return Intrinsics.areEqual(this.gdLabel, params.gdLabel) && Intrinsics.areEqual(this.originUri, params.originUri) && this.isFromPush == params.isFromPush && this.isFromMultiAccountPush == params.isFromMultiAccountPush && Intrinsics.areEqual(this.pushType, params.pushType) && Intrinsics.areEqual(this.scene, params.scene);
        }

        public int hashCode() {
            String str = this.gdLabel;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.originUri;
            int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isFromPush ? 1231 : 1237)) * 31) + (this.isFromMultiAccountPush ? 1231 : 1237)) * 31) + this.pushType.hashCode()) * 31;
            String str3 = this.scene;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Params(gdLabel=");
            sb.append(this.gdLabel);
            sb.append(", originUri=");
            sb.append(this.originUri);
            sb.append(", isFromPush=");
            sb.append(this.isFromPush);
            sb.append(", isFromMultiAccountPush=");
            sb.append(this.isFromMultiAccountPush);
            sb.append(", pushType=");
            sb.append(this.pushType);
            sb.append(", scene=");
            sb.append(this.scene);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getGdLabel() {
            return this.gdLabel;
        }

        public final String getOriginUri() {
            return this.originUri;
        }

        public final PushType getPushType() {
            return this.pushType;
        }

        public final String getScene() {
            return this.scene;
        }

        public final boolean isFromMultiAccountPush() {
            return this.isFromMultiAccountPush;
        }

        public final boolean isFromPush() {
            return this.isFromPush;
        }

        public Params() {
            this(null, null, false, false, DefaultPushType.INSTANCE, null);
        }

        public final void setFromMultiAccountPush(boolean z) {
            this.isFromMultiAccountPush = z;
        }

        public final void setFromPush(boolean z) {
            this.isFromPush = z;
        }

        public final void setScene(String str) {
            this.scene = str;
        }

        public final void setPushType(PushType pushType) {
            Intrinsics.checkNotNullParameter(pushType, "<set-?>");
            this.pushType = pushType;
        }

        public Params(String str, String str2, boolean z, boolean z2, PushType pushType, String str3) {
            Intrinsics.checkNotNullParameter(pushType, "pushType");
            this.gdLabel = str;
            this.originUri = str2;
            this.isFromPush = z;
            this.isFromMultiAccountPush = z2;
            this.pushType = pushType;
            this.scene = str3;
        }
    }

    /* loaded from: classes49.dex */
    public static final class ParamsBuilder {
        public static final Companion LJI = new Companion();
        public String LIZ;
        public String LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
        public PushType LJ = DefaultPushType.INSTANCE;
        public String LJFF;

        public static final class Companion {
            @JvmStatic
            public static Params LIZ(final Uri uri, final boolean z, final PushType pushType, final String str) {
                Intrinsics.checkNotNullParameter(pushType, "pushType");
                Function1<ParamsBuilder, Unit> function1 = new Function1<ParamsBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.push.IPushParamsManager$ParamsBuilder$Companion$buildByUri$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IPushParamsManager.ParamsBuilder paramsBuilder) {
                        String queryParameter;
                        IPushParamsManager.ParamsBuilder build = paramsBuilder;
                        Intrinsics.checkNotNullParameter(build, "$this$build");
                        Uri uri2 = uri;
                        String string = null;
                        if (uri2 != null) {
                            queryParameter = uri2.getQueryParameter("gd_label");
                        } else {
                            queryParameter = null;
                        }
                        build.LIZ = queryParameter;
                        Uri uri3 = uri;
                        if (uri3 != null) {
                            string = uri3.toString();
                        }
                        build.LIZIZ = string;
                        build.LIZJ = true;
                        build.LIZLLL = z;
                        PushType pushType2 = pushType;
                        Intrinsics.checkNotNullParameter(pushType2, "<set-?>");
                        build.LJ = pushType2;
                        build.LJFF = str;
                        return Unit.INSTANCE;
                    }
                };
                ParamsBuilder paramsBuilder = new ParamsBuilder();
                function1.invoke(paramsBuilder);
                return new Params(paramsBuilder.LIZ, paramsBuilder.LIZIZ, paramsBuilder.LIZJ, paramsBuilder.LIZLLL, paramsBuilder.LJ, paramsBuilder.LJFF);
            }
        }
    }
}
