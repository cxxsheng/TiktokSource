package com.ss.android.ugc.aweme.header;

import X.C410370FwG;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class YSZAnchorCommentHeaderView extends AbsCommentHeaderView {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10345t = 0;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10346m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public Map<String, String> s;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d04d6;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.YingShiZong;
    }

    public final TextView LJJ() {
        return (TextView) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        if (LJFF().getVisibility() == 0) {
            LJJI();
        }
    }

    public final void LJJI() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(this.s);
        eventMapBuilderNewBuilder.appendParam("enter_from", "comment_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_ip_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.header.YSZAnchorCommentHeaderView", "com.ss.android.ugc.aweme.header.YSZAnchorCommentHeaderView", "logPanelAnchorShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        String aid;
        String title;
        String titleTag;
        String id;
        AnchorInfo anchorInfo;
        String id2;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        FragmentActivity fragmentActivity;
        AnchorInfo anchorInfo5;
        boolean z;
        Aweme awemeLIZLLL = LIZLLL();
        String str = "";
        if (awemeLIZLLL != null && (anchorInfo5 = awemeLIZLLL.getAnchorInfo()) != null) {
            boolean z2 = false;
            LJIJJ(0);
            if (anchorInfo5.getIcon() != null && !C410370FwG.LIZ(anchorInfo5.getIcon().getUrlList())) {
                FrescoHelper.LJIIL((RemoteImageView) this.j.getValue(), anchorInfo5.getIcon(), new BaseControllerListener<ImageInfo>() { // from class: X.0d0d
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        ((DraweeView) this.LIZ.j.getValue()).setImageDrawable(ContextCompat.getDrawable(this.LIZ.a, R.drawable.__res_0x7f0808c6));
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageFailed(String str2, Throwable th) {
                        ((DraweeView) this.LIZ.j.getValue()).setImageDrawable(ContextCompat.getDrawable(this.LIZ.a, R.drawable.__res_0x7f0808c6));
                    }
                });
            } else {
                ((DraweeView) this.j.getValue()).setImageDrawable(ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f0808c6));
            }
            boolean zIsEmpty = TextUtils.isEmpty(anchorInfo5.getTitleTag());
            boolean zIsEmpty2 = TextUtils.isEmpty(anchorInfo5.getTitle());
            View view = (View) this.f10346m.getValue();
            if (!zIsEmpty && !zIsEmpty2) {
                z = true;
            } else {
                z = false;
            }
            UtilityKotlinExtentionsKt.LJ(view, z);
            ((TextView) this.l.getValue()).setText(anchorInfo5.getTitleTag());
            UtilityKotlinExtentionsKt.LJ((View) this.l.getValue(), !zIsEmpty);
            ((TextView) this.n.getValue()).setText(anchorInfo5.getTitle());
            UtilityKotlinExtentionsKt.LJ((View) this.n.getValue(), !zIsEmpty2);
            if (TextUtils.isEmpty(anchorInfo5.getExtra())) {
                LJJII("查看详情", "", false, false);
            } else {
                try {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(anchorInfo5.getExtra()), "ent_comment_anchor_text");
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "suffix");
                    if (!TextUtils.isEmpty(string)) {
                        z2 = true;
                    }
                    UtilityKotlinExtentionsKt.LJ(LJJ(), z2);
                    LJJ().setText(string);
                    LJJIFFI(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.ys", "dis1v", "java/lang/Exception", ProfileManager.VERSION);
                    LJIJJ(8);
                    e.getMessage();
                }
            }
        }
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            CommentService.LIZ.getClass();
            CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(fragmentActivity);
            if (commentColorModeLLIL == null) {
                commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
            }
            ((TextView) this.l.getValue()).setTextColor(CommentColorUtil.LIZ(this.a, R.color.TextPrimary, commentColorModeLLIL));
            ((TextView) this.n.getValue()).setTextColor(CommentColorUtil.LIZ(this.a, R.color.TextPrimary, commentColorModeLLIL));
            ((ImageView) this.f10346m.getValue()).setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f0600f2, commentColorModeLLIL), PorterDuff.Mode.SRC_OVER));
            LJJ().getBackground().setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.BGInput, commentColorModeLLIL), PorterDuff.Mode.SRC_OVER));
            LJJ().setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            ((TextView) this.p.getValue()).setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            ((View) this.q.getValue()).getBackground().setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(this.a, R.color.__res_0x7f060187, commentColorModeLLIL), PorterDuff.Mode.SRC_OVER));
            ((TextView) this.r.getValue()).setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            ((ImageView) this.k.getValue()).setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL), PorterDuff.Mode.SRC_IN));
        }
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(LJJ().getText())) {
            arrayList.add(LJJ().getText().toString());
        }
        if (!TextUtils.isEmpty(((TextView) this.p.getValue()).getText())) {
            arrayList.add(((TextView) this.p.getValue()).getText().toString());
        }
        if (!TextUtils.isEmpty(((TextView) this.r.getValue()).getText())) {
            arrayList.add(((TextView) this.r.getValue()).getText().toString());
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
        this.s.put("previous_page", "comment_panel");
        Map<String, String> map = this.s;
        Intrinsics.checkNotNull(strJoin);
        map.put("label", strJoin);
        Map<String, String> map2 = this.s;
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 == null || (aid = awemeLIZLLL2.getAid()) == null) {
            aid = "";
        }
        map2.put("group_id", aid);
        Map<String, String> map3 = this.s;
        Aweme awemeLIZLLL3 = LIZLLL();
        if (awemeLIZLLL3 == null || (anchorInfo4 = awemeLIZLLL3.getAnchorInfo()) == null || (title = anchorInfo4.getTitle()) == null) {
            title = "";
        }
        map3.put("ysz_name", title);
        Map<String, String> map4 = this.s;
        Aweme awemeLIZLLL4 = LIZLLL();
        if (awemeLIZLLL4 == null || (anchorInfo3 = awemeLIZLLL4.getAnchorInfo()) == null || (titleTag = anchorInfo3.getTitleTag()) == null) {
            titleTag = "";
        }
        map4.put("ysz_type", titleTag);
        Map<String, String> map5 = this.s;
        Aweme awemeLIZLLL5 = LIZLLL();
        if (awemeLIZLLL5 == null || (anchorInfo2 = awemeLIZLLL5.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
            id = "";
        }
        map5.put("ysz_cid", id);
        Map<String, String> map6 = this.s;
        Aweme awemeLIZLLL6 = LIZLLL();
        if (awemeLIZLLL6 != null && (anchorInfo = awemeLIZLLL6.getAnchorInfo()) != null && (id2 = anchorInfo.getId()) != null) {
            str = id2;
        }
        map6.put("anchor_id", str);
        if (LJFF().getVisibility() == 0) {
            LJJI();
        }
    }

    public final void LJJIFFI(JSONObject jSONObject) {
        String string;
        JSONArray jSONArray = null;
        if (jSONObject != null) {
            try {
                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "field");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.ys", "prsec4lin1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            String string2 = JSONArrayProtectorUtils.getString(jSONArray, 0);
            if (jSONArray.length() <= 1) {
                string = "";
            } else {
                string = JSONArrayProtectorUtils.getString(jSONArray, 1);
            }
            boolean z = !TextUtils.isEmpty(string2);
            boolean z2 = !TextUtils.isEmpty(string);
            if (z && z2) {
                LJJII(string2, string, true, true);
                return;
            }
            if (z) {
                if (z2) {
                    return;
                }
                LJJII(string2, "详情", true, true);
                return;
            } else if (z2) {
                LJJII(string, "详情", true, true);
                return;
            } else {
                LJJII("查看详情", "", false, false);
                return;
            }
        }
        LJJII("查看详情", "", false, false);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        AnchorInfo anchorInfo;
        String openUrl;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme awemeLIZLLL = LIZLLL();
        if (awemeLIZLLL != null && (anchorInfo = awemeLIZLLL.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
            Uri uri = Uri.parse(openUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!Intrinsics.areEqual(str, "previous_page")) {
                    builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            builderClearQuery.appendQueryParameter("previous_page", "comment_panel");
            Uri uriBuild = builderClearQuery.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Map<String, String> map = this.s;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            builderBuildUpon.appendQueryParameter("enter_from", "comment_panel_top_anchor");
            builderBuildUpon.appendQueryParameter("enter_position", "comment_panel_top_anchor");
            SmartRouter.buildRoute(this.a, builderBuildUpon.toString()).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(this.s);
            eventMapBuilderNewBuilder.appendParam("enter_from", "comment_panel");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_ip_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.header.YSZAnchorCommentHeaderView", "com.ss.android.ugc.aweme.header.YSZAnchorCommentHeaderView", "logPanelAnchorClick", "()V", "0");
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YSZAnchorCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 580));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 585));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 581));
        this.f10346m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 582));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 584));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 583));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 578));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 577));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 579));
        this.s = new LinkedHashMap();
    }

    public final void LJJII(String str, String str2, boolean z, boolean z2) {
        UtilityKotlinExtentionsKt.LJ((View) this.p.getValue(), true);
        UtilityKotlinExtentionsKt.LJ((View) this.r.getValue(), z);
        UtilityKotlinExtentionsKt.LJ((View) this.q.getValue(), z2);
        TextView textView = (TextView) this.p.getValue();
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = (TextView) this.r.getValue();
        if (str2 == null) {
            str2 = "";
        }
        textView2.setText(str2);
    }
}
