package com.ss.android.ugc.aweme.teen.search.general.card.wiki;

import X.C05TV;
import X.C0XNL;
import X.C1310450k64;
import X.C1310620k6L;
import X.C1320550kMM;
import X.C2203208dP;
import X.C2227308hI;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310660k6P;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS36S0010000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class WikiBackupView extends LinearLayout implements InterfaceC1310660k6P<TeenWikiCard> {
    public static final Lazy<CircleOptions> e = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(182));
    public Map<Integer, View> a;
    public C1310620k6L b;
    public C1310450k64 c;
    public final C05TV d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.05TV] */
    public WikiBackupView(Context ctx) {
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = new LinkedHashMap();
        setOrientation(1);
        LinearLayout.inflate(ctx, R.layout.__res_0x7f0d36d8, this);
        ((RecyclerView) LIZ(R.id.vx8)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.d = new RecyclerView.ItemDecoration() { // from class: X.05TV
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = -1;
                }
                if (childAdapterPosition != itemCount) {
                    outRect.right = UnitUtils.dp2px(8);
                }
            }
        };
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.sea.gen.car.wiki.WikiBackupView", "com_ss_android_ugc_aweme_teen_search_general_card_wiki_WikiBackupView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        int i;
        ImageView imageView = (ImageView) LIZ(R.id._4_c_res_0x7f0acab9);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        UiExtKt.LJ(LIZ(R.id._4_f_res_0x7f0acabc), new ALambdaS36S0010000_28(z, 3));
        UiExtKt.LJ(LIZ(R.id._4_b_res_0x7f0acab8), new ALambdaS36S0010000_28(z, 4));
        UiExtKt.LJ(LIZ(R.id._4_d_res_0x7f0acaba), new ALambdaS36S0010000_28(z, 5));
    }

    @Override // X.InterfaceC1310660k6P
    public final void LJJJI(TeenWikiCard teenWikiCard) {
        int i;
        int i2;
        final TeenWikiCard data = teenWikiCard;
        Intrinsics.checkNotNullParameter(data, "data");
        final TeenMinorKnowledge knowledgeInfo = data.getKnowledgeInfo();
        boolean z = true;
        if (knowledgeInfo != null) {
            C2203208dP.LIZIZ(this, new InterfaceC1067450dm8() { // from class: X.0k6M
                @Override // X.InterfaceC1067450dm8
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 parentTrackNode() {
                    TeenAmeBaseFragment teenAmeBaseFragment;
                    C1310450k64 c1310450k64 = this.c;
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

                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    Long wikiId;
                    int i3;
                    String strOptString;
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.LIZJ("encyclopedia", "show_type", false, "default");
                    if (knowledgeInfo.isNewWiki()) {
                        wikiId = knowledgeInfo.getNewWikiId();
                    } else {
                        wikiId = knowledgeInfo.getWikiId();
                    }
                    params.LIZJ(wikiId, "pedia_id", false, "default");
                    params.LIZJ(knowledgeInfo.getPointId(), "knowledge_keyword_id", false, "default");
                    params.LIZJ(knowledgeInfo.getTitle(), "knowledge_keyword_title", false, "default");
                    if (knowledgeInfo.isNewWiki()) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    params.LIZJ(Integer.valueOf(i3), "encyclopedia_type", false, "default");
                    JSONObject mobData = data.getMobData();
                    if (mobData != null) {
                        strOptString = mobData.optString("search_attach_info");
                    } else {
                        strOptString = null;
                    }
                    params.LIZJ(strOptString, "search_attach_info", false, "default");
                }
            });
            TextView textView = (TextView) LIZ(R.id._4___res_0x7f0acab4);
            if (knowledgeInfo.isNewWiki()) {
                i2 = R.string.__res_0x7f118a1b;
            } else {
                i2 = R.string.__res_0x7f118a1e;
            }
            textView.setText(i2);
            ((TextView) LIZ(R.id._4_f_res_0x7f0acabc)).setText(C1320550kMM.LIZ(knowledgeInfo.getTitle()));
            ((TextView) LIZ(R.id._4_b_res_0x7f0acab8)).setText(C1320550kMM.LIZ(knowledgeInfo.getAbstract()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.dv2), new ACListenerS16S0200000_2(this, knowledgeInfo, 1126));
            if (knowledgeInfo.getHeadImage() == null) {
                LIZIZ(false);
            } else {
                LIZIZ(true);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(knowledgeInfo.getHeadImage()));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085e8a);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f085e8a;
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.circle(e.getValue());
                lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id._4_c_res_0x7f0acab9));
                lightenImageRequestBuilderLoad.display();
            }
        }
        View viewLIZ = LIZ(R.id.vx7);
        List<TeenMinorKnowledge> relatedKnowledgeList = data.getRelatedKnowledgeList();
        if (relatedKnowledgeList != null && !relatedKnowledgeList.isEmpty()) {
            z = false;
        }
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        viewLIZ.setVisibility(i);
        List<TeenMinorKnowledge> relatedKnowledgeList2 = data.getRelatedKnowledgeList();
        if (relatedKnowledgeList2 != null) {
            C1310620k6L c1310620k6L = this.b;
            if (c1310620k6L != null) {
                List<TeenMinorKnowledge> list = relatedKnowledgeList2.subList(0, Math.min(8, relatedKnowledgeList2.size()));
                Intrinsics.checkNotNullParameter(list, "list");
                ((ArrayList) c1310620k6L.b).clear();
                ((ArrayList) c1310620k6L.b).addAll(list);
                c1310620k6L.notifyDataSetChanged();
            }
            ((RecyclerView) LIZ(R.id.vx8)).setAdapter(this.b);
        }
    }
}
