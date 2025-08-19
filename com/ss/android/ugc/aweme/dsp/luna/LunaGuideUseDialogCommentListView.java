package com.ss.android.ugc.aweme.dsp.luna;

import X.C0XNL;
import X.C21754419yF;
import X.C21754519yG;
import X.C2176671A0o;
import X.C2197801AtD;
import X.C2198111Ati;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.EmptyGuideUseLunaDialogComment;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogComment;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUser;
import com.ss.android.ugc.aweme.apibean.SingleSongInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaGuideUseDialogCommentListView extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public TextView a;
    public TextView b;
    public final C2197801AtD c;

    public final C2197801AtD getCommentListAdapter() {
        return this.c;
    }

    private final List<GuideUseLunaDialogComment> getDefaultComment() {
        C21754419yF c21754419yF = C21754519yG.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C21754419yF c21754419yF2 = C21754519yG.LIZ;
        C21754419yF c21754419yF3 = (C21754419yF) settingsManager.getValueSafely("music_guide_luna_dialog_comment_style_config", C21754419yF.class, c21754419yF2);
        if (c21754419yF3 != null) {
            c21754419yF2 = c21754419yF3;
        }
        List<C2176671A0o> listShuffled = CollectionsKt__CollectionsJVMKt.shuffled(c21754419yF2.LIZ());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
        for (C2176671A0o c2176671A0o : listShuffled) {
            GuideUseLunaDialogComment guideUseLunaDialogComment = new GuideUseLunaDialogComment();
            guideUseLunaDialogComment.setContent(c2176671A0o.LIZIZ());
            guideUseLunaDialogComment.setDiggNum(Integer.valueOf(Integer.parseInt(c2176671A0o.LIZJ())));
            GuideUseLunaDialogUser guideUseLunaDialogUser = new GuideUseLunaDialogUser();
            guideUseLunaDialogUser.setNickName(c2176671A0o.LIZLLL());
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(c2176671A0o.LIZ()));
            guideUseLunaDialogUser.setAvatarThumb(urlModel);
            guideUseLunaDialogComment.setUserInfo(guideUseLunaDialogUser);
            arrayList.add(guideUseLunaDialogComment);
        }
        return arrayList;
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaGuideUseDialogCommentListView", "com_ss_android_ugc_aweme_dsp_luna_LunaGuideUseDialogCommentListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(GuideUseLunaDialogInfoResponse guideUseLunaDialogInfoResponse) {
        List<GuideUseLunaDialogComment> comments;
        SingleSongInfo singleSongInfo;
        Integer commentCount;
        List<GuideUseLunaDialogComment> comments2 = null;
        if (guideUseLunaDialogInfoResponse != null && guideUseLunaDialogInfoResponse.getComments() != null && guideUseLunaDialogInfoResponse != null && (comments = guideUseLunaDialogInfoResponse.getComments()) != null && comments.size() > 2) {
            C2197801AtD c2197801AtD = this.c;
            if (guideUseLunaDialogInfoResponse != null) {
                comments2 = guideUseLunaDialogInfoResponse.getComments();
            }
            c2197801AtD.setData(comments2);
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(getContext().getResources().getString(R.string.__res_0x7f115c0d));
            }
            if (guideUseLunaDialogInfoResponse != null && (singleSongInfo = guideUseLunaDialogInfoResponse.getSingleSongInfo()) != null && (commentCount = singleSongInfo.getCommentCount()) != null) {
                int iIntValue = commentCount.intValue();
                TextView textView2 = this.a;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.a;
                if (textView3 != null) {
                    textView3.setText(C2198111Ati.LIZ(iIntValue));
                }
                TextView textView4 = this.a;
                if (textView4 != null) {
                    textView4.setContentDescription(C2198111Ati.LIZ(iIntValue));
                    return;
                }
                return;
            }
            return;
        }
        TextView textView5 = this.b;
        if (textView5 != null) {
            textView5.setText(getContext().getResources().getString(R.string.__res_0x7f115c0c));
        }
        this.c.setData(getDefaultComment());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaGuideUseDialogCommentListView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C2197801AtD c2197801AtD = new C2197801AtD(0);
        this.c = c2197801AtD;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d241b, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1zx_res_0x7f0ab5d4);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1zy_res_0x7f0ab5d5);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.eb5);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.dsp.luna.LunaGuideUseDialogCommentListView$init$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView.setAdapter(c2197801AtD);
            c2197801AtD.setData(CollectionsKt__CollectionsKt.listOf((Object[]) new EmptyGuideUseLunaDialogComment[]{new EmptyGuideUseLunaDialogComment(), new EmptyGuideUseLunaDialogComment(), new EmptyGuideUseLunaDialogComment()}));
        }
    }
}
