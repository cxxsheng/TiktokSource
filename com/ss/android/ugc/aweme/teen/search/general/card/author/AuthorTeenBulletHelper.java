package com.ss.android.ugc.aweme.teen.search.general.card.author;

import X.C03B7;
import X.C1310450k64;
import X.C1532060prV;
import X.C1972707hK;
import X.C2203208dP;
import X.C2224908gu;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310660k6P;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import com.ss.android.ugc.aweme.teen.search.general.ui.widget.TeenSearchAuthorItemView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AuthorTeenBulletHelper extends AbsTeenBulletItemHelper<User> implements InterfaceC1067450dm8 {
    public final C1310450k64 g;
    public final String h;
    public final Lazy i;
    public final Map<String, String> j;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    /* loaded from: classes.dex */
    public static final class SingleAuthorCardData {

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public final Map<String, String> extra;

        @SerializedName("user")
        public final User user;

        public final SingleAuthorCardData copy(User user, Map<String, String> map) {
            return new SingleAuthorCardData(user, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SingleAuthorCardData)) {
                return false;
            }
            SingleAuthorCardData singleAuthorCardData = (SingleAuthorCardData) obj;
            return Intrinsics.areEqual(this.user, singleAuthorCardData.user) && Intrinsics.areEqual(this.extra, singleAuthorCardData.extra);
        }

        public int hashCode() {
            User user = this.user;
            int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
            Map<String, String> map = this.extra;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SingleAuthorCardData(user=");
            sb.append(this.user);
            sb.append(", extra=");
            sb.append(this.extra);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final User getUser() {
            return this.user;
        }

        public SingleAuthorCardData() {
            this(null, null);
        }

        public SingleAuthorCardData(User user, Map<String, String> map) {
            this.user = user;
            this.extra = map;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final void LIZ() {
        TeenBulletItemContainerView teenBulletItemContainerView = this.c;
        if (teenBulletItemContainerView != null) {
            C2203208dP.LIZIZ(teenBulletItemContainerView, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper, X.InterfaceC1310170k5c
    public final void a0() {
        TeenBulletItemContainerView teenBulletItemContainerView = this.c;
        if (teenBulletItemContainerView != null) {
            C2224908gu.LIZLLL(teenBulletItemContainerView);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJFF() {
        if (C1532060prV.LJFF()) {
            return "https://tosv.byted.org/obj/gecko-internal/10732/gecko/resource/ky_fe_author_mini_card_lynx/lynx/kyApp/components/MiniAuthorCard/template.js";
        }
        return "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10731/gecko/resource/ky_fe_author_mini_card_lynx/lynx/kyApp/components/MiniAuthorCard/template.js";
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        TeenAmeBaseFragment teenAmeBaseFragment;
        C1310450k64 c1310450k64 = this.g;
        if (c1310450k64 != null) {
            teenAmeBaseFragment = c1310450k64.LIZ;
        } else {
            teenAmeBaseFragment = null;
        }
        if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
            return null;
        }
        return (InterfaceC1067450dm8) teenAmeBaseFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        User user = (User) this.e;
        if (user != null) {
            params.LIZJ(user.getUid(), "author_id", false, "default");
            HashMap<String, String> mobParams = user.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("search_attach_info");
            } else {
                str = null;
            }
            params.LIZJ(str, "search_attach_info", false, "default");
        }
        params.LIZJ("author_card", "show_type", false, "default");
    }

    public AuthorTeenBulletHelper(C1310450k64 c1310450k64) {
        super(c1310450k64);
        this.g = c1310450k64;
        this.h = "teen_bullet_author";
        this.i = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 684));
        this.j = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "general_search"), TuplesKt.to("enter_method", "follow_small_card_button"), TuplesKt.to("show_type", "author_card"), TuplesKt.to("is_teen_mode", ProfileManager.VERSION), TuplesKt.to("is_fullscreen", "0"));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final Object LIZLLL(User user) {
        String str;
        String str2;
        String strAl1;
        User user2 = user;
        if (user2 == null) {
            return null;
        }
        Map<String, String> map = this.j;
        String uid = user2.getUid();
        String str3 = "";
        if (uid == null) {
            uid = "";
        }
        map.put("author_id", uid);
        Map<String, String> map2 = this.j;
        String uid2 = user2.getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        map2.put("to_user_id", uid2);
        Map<String, String> map3 = this.j;
        String requestId = user2.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map3.put("request_id", requestId);
        Map<String, String> map4 = this.j;
        HashMap<String, String> mobParams = user2.getMobParams();
        if (mobParams == null || (str = mobParams.get("search_attach_info")) == null) {
            str = "";
        }
        map4.put("search_attach_info", str);
        Map<String, String> map5 = this.j;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.i.getValue();
        if (teenSearchGeneralViewModel == null || (str2 = teenSearchGeneralViewModel.i) == null) {
            str2 = "";
        }
        map5.put("search_id", str2);
        Map<String, String> map6 = this.j;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel2 = (TeenSearchGeneralViewModel) this.i.getValue();
        if (teenSearchGeneralViewModel2 == null || (strAl1 = teenSearchGeneralViewModel2.al1()) == null) {
            strAl1 = "";
        }
        map6.put("search_keyword", strAl1);
        Map<String, String> map7 = this.j;
        String uid3 = user2.getUid();
        if (uid3 != null) {
            str3 = uid3;
        }
        map7.put("search_result_id", str3);
        this.j.put("log_pb", C1972707hK.LIZ.LJFF(user2.getRequestId()));
        return GsonUtil.toJson(new SingleAuthorCardData(user2, this.j));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final InterfaceC1310660k6P<User> LIZJ(Context ctx, C1310450k64 c1310450k64) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TeenSearchAuthorItemView teenSearchAuthorItemView = new TeenSearchAuthorItemView(ctx, null, 6, 0);
        teenSearchAuthorItemView.setVhContext(c1310450k64);
        return teenSearchAuthorItemView;
    }
}
