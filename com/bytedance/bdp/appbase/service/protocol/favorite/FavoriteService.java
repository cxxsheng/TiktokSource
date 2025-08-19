package com.bytedance.bdp.appbase.service.protocol.favorite;

import android.content.Context;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class FavoriteService extends ContextService<BdpAppContext> {
    public volatile Type a;

    public interface ShowFavoriteGuideCallback {
        void callBack(SandboxJsonObject sandboxJsonObject);
    }

    public abstract Chain<DataFetchResult<AddFavoriteResult>> addToFavorites(String str, AddFavoriteConfig addFavoriteConfig);

    public abstract DataFetchResult<Set<String>> getFavoritesFromLocal();

    public abstract Chain<DataFetchResult<GetFavoritesResult>> getFavoritesFromNet();

    public abstract boolean isDisplayFavoriteEnter(boolean z);

    public abstract boolean isFavoriteCurrentMiniApp();

    public abstract Chain<DataFetchResult<JSONObject>> moveInFavorites(String str, String str2, boolean z);

    public abstract void onClickFavoriteAction(Context context, boolean z);

    public abstract void refreshFavoriteList(boolean z);

    public abstract Chain<DataFetchResult<JSONObject>> removeFromFavorites(String str);

    public abstract void reportMoreClickWhenFavoriteGuideShow();

    public abstract Chain<BaseOperateResult> showFavoriteGuide(String str, String str2, String str3, ShowFavoriteGuideCallback showFavoriteGuideCallback);

    public static final class AddFavoriteConfig {
        public final boolean LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;

        public AddFavoriteConfig() {
            this(false, false, false, 7, null);
        }

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AddFavoriteConfig) {
                return CheckNpe.checkEqual(((AddFavoriteConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("FavoriteService$AddFavoriteConfig:%s,%s,%s", LIZ());
        }

        public final boolean getDefaultNotifyHint() {
            return this.LIZIZ;
        }

        public final boolean getNotifyResult() {
            return this.LIZ;
        }

        public final boolean getWithUIChange() {
            return this.LIZJ;
        }

        public AddFavoriteConfig(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i & 1) != 0 ? false : z;
            z2 = (i & 2) != 0 ? false : z2;
            z3 = (i & 4) != 0 ? false : z3;
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = z3;
        }
    }

    public static final class AddFavoriteResult {
        public final boolean LIZ;
        public final JSONObject LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddFavoriteResult)) {
                return false;
            }
            AddFavoriteResult addFavoriteResult = (AddFavoriteResult) obj;
            return this.LIZ == addFavoriteResult.LIZ && Intrinsics.areEqual(this.LIZIZ, addFavoriteResult.LIZIZ);
        }

        public final int hashCode() {
            int i = (this.LIZ ? 1231 : 1237) * 31;
            JSONObject jSONObject = this.LIZIZ;
            return i + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AddFavoriteResult(isFirst=");
            sb.append(this.LIZ);
            sb.append(", serverResponse=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final JSONObject getServerResponse() {
            return this.LIZIZ;
        }

        public AddFavoriteResult(boolean z, JSONObject jSONObject) {
            this.LIZ = z;
            this.LIZIZ = jSONObject;
        }
    }

    public static final class GetFavoritesResult {
        public final JSONObject LIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GetFavoritesResult) && Intrinsics.areEqual(this.LIZ, ((GetFavoritesResult) obj).LIZ);
        }

        public final int hashCode() {
            JSONObject jSONObject = this.LIZ;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetFavoritesResult(serverResponse=");
            sb.append(this.LIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final JSONObject getServerResponse() {
            return this.LIZ;
        }

        public GetFavoritesResult(JSONObject jSONObject) {
            this.LIZ = jSONObject;
        }
    }

    public enum Type {
        NoBubble("no_bubble"),
        DeveloperTop("developer_top"),
        DeveloperBottom("developer_bottom"),
        NewGuide("new_guide");

        public final String type;

        public final String getType() {
            return this.type;
        }

        Type(String str) {
            this.type = str;
        }
    }

    public final Type getCurrentType() {
        return this.a;
    }

    public final void setCurrentType(Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.a = type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = Type.NoBubble;
    }

    public static /* synthetic */ Chain showFavoriteGuide$default(FavoriteService favoriteService, String str, String str2, String str3, ShowFavoriteGuideCallback showFavoriteGuideCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                showFavoriteGuideCallback = null;
            }
            return favoriteService.showFavoriteGuide(str, str2, str3, showFavoriteGuideCallback);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFavoriteGuide");
    }
}
