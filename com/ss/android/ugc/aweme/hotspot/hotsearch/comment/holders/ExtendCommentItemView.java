package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C0XNL;
import X.C859310Xgc;
import X.C859460Xgr;
import X.C859600Xh5;
import X.C859610Xh6;
import X.C859620Xh7;
import X.C859660XhB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.ExtendCommentStruct;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.SortType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ExtendCommentItemView extends FrameLayout {
    public final int a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public ExtendCommentStruct g;
    public C859310Xgc h;

    private final DuxTextView getCommentTitleTv() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final SmartImageView getCoverImgView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DuxTextView getDiscussNumTv() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final DuxTextSwitcher getCommentTextSwitcher() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextSwitcher) value;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.ext43", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_ExtendCommentItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendCommentItemView(Context context, int i) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1613, this, true);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 462));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 461));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 463));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 460));
    }

    public final void LIZ(ExtendCommentStruct extendCommentStruct, C859310Xgc viewModel) {
        long jLongValue;
        boolean z;
        ArrayList arrayList;
        String nickname;
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (extendCommentStruct == null) {
            return;
        }
        this.g = extendCommentStruct;
        this.h = viewModel;
        String wordCover = extendCommentStruct.getWordCover();
        if (wordCover != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(wordCover);
            lightenImageRequestBuilderLoad.into(getCoverImgView());
            lightenImageRequestBuilderLoad.LJIIZILJ = UGFileUtilsKt.getContext().getDrawable(R.drawable.__res_0x7f08254f);
            lightenImageRequestBuilderLoad.LJIJJ = UGFileUtilsKt.getContext().getDrawable(R.drawable.__res_0x7f08256e);
            lightenImageRequestBuilderLoad.display();
        }
        getCommentTitleTv().setText(extendCommentStruct.getSentence());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Long discussingPv = extendCommentStruct.getDiscussingPv();
        if (discussingPv != null) {
            jLongValue = discussingPv.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZ = C859460Xgr.LIZ(jLongValue, context);
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getDiscussNumTv().setVisibility(8);
        } else {
            getDiscussNumTv().setVisibility(0);
            getDiscussNumTv().setText(strLIZ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<Comment> commentList = extendCommentStruct.getCommentList();
        if (commentList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(commentList, 10));
            Iterator<Comment> it = commentList.iterator();
            while (it.hasNext()) {
                Comment next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                User user = next.getUser();
                if (user != null) {
                    nickname = user.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append((char) 65306);
                sb.append(next.getText());
                List<CommentImageStruct> imageList = next.getImageList();
                if (imageList != null && !imageList.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                String str2 = "";
                if (z2) {
                    str = "";
                } else {
                    str = "[查看图片]";
                }
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String cid = next.getCid();
                if (cid != null) {
                    str2 = cid;
                }
                linkedHashMap.put(strRelease, str2);
                arrayList.add(strRelease);
            }
        } else {
            arrayList = null;
        }
        if ((arrayList instanceof ArrayList) && arrayList != null && !arrayList.isEmpty()) {
            getCommentTextSwitcher().setVisibility(0);
            getCommentTextSwitcher().LIZ(new C859610Xh6(new C859660XhB(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060198)), Float.valueOf(13.0f), null, 12), new C859600Xh5(5000L, 5), new C859620Xh7(arrayList), null, false, 1, null, 358));
            getCommentTextSwitcher().setText((CharSequence) arrayList.get(0));
            getCommentTextSwitcher().setIndex(1);
            getCommentTextSwitcher().setHistoryRepeatCount(1);
        } else {
            getCommentTextSwitcher().setVisibility(8);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS243S0300000_20(this, (ExtendCommentItemView) linkedHashMap, (Map<String, String>) extendCommentStruct, (ExtendCommentStruct) 13));
    }

    public final void LIZIZ(String str, String str2, String str3) {
        String previousPage;
        String sentenceId;
        String sentence;
        String sentenceId2;
        String sentence2;
        String searchParam;
        String str4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        HotSearchCommentParam hotSearchCommentParam;
        String hotspotParam;
        HotSearchCommentParam hotSearchCommentParam2;
        HotSearchCommentParam hotSearchCommentParam3;
        HotSearchCommentParam hotSearchCommentParam4;
        HotSearchCommentParam hotSearchCommentParam5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        C859310Xgc c859310Xgc = this.h;
        SortType sortType = null;
        if (c859310Xgc != null && (hotSearchCommentParam5 = c859310Xgc.h) != null) {
            previousPage = hotSearchCommentParam5.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        ExtendCommentStruct extendCommentStruct = this.g;
        if (extendCommentStruct != null) {
            sentenceId = extendCommentStruct.getSentenceId();
        } else {
            sentenceId = null;
        }
        eventMapBuilderNewBuilder.appendParam("ac_sentence_id", sentenceId);
        ExtendCommentStruct extendCommentStruct2 = this.g;
        if (extendCommentStruct2 != null) {
            sentence = extendCommentStruct2.getSentence();
        } else {
            sentence = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", sentence);
        C859310Xgc c859310Xgc2 = this.h;
        if (c859310Xgc2 != null && (hotSearchCommentParam4 = c859310Xgc2.h) != null) {
            sentenceId2 = hotSearchCommentParam4.getSentenceId();
        } else {
            sentenceId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_sentence_id", sentenceId2);
        C859310Xgc c859310Xgc3 = this.h;
        if (c859310Xgc3 != null && (hotSearchCommentParam3 = c859310Xgc3.h) != null) {
            sentence2 = hotSearchCommentParam3.getSentence();
        } else {
            sentence2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_trending_topic", sentence2);
        C859310Xgc c859310Xgc4 = this.h;
        if (c859310Xgc4 != null && (hotSearchCommentParam2 = c859310Xgc4.h) != null) {
            searchParam = hotSearchCommentParam2.getSearchParam();
        } else {
            searchParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
        C859310Xgc c859310Xgc5 = this.h;
        if (c859310Xgc5 != null) {
            sortType = c859310Xgc5.f;
        }
        if (sortType == SortType.MIX) {
            str4 = "general";
        } else {
            str4 = "latest";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str4);
        eventMapBuilderNewBuilder.appendParam("item_rank", this.a);
        C859310Xgc c859310Xgc6 = this.h;
        if (c859310Xgc6 != null && (hotSearchCommentParam = c859310Xgc6.h) != null && (hotspotParam = hotSearchCommentParam.getHotspotParam()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(hotspotParam);
                String strOptString = jSONObject.optString("trending_topic");
                jSONObject.put("page_sentence_id", jSONObject.optString("ac_sentence_id"));
                jSONObject.put("page_trending_topic", strOptString);
                jSONObject.put("trending_topic", str3);
                jSONObject.put("ac_sentence_id", str2);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.com4.hol1.ext43", "mod3sen7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        eventMapBuilderNewBuilder.appendParam("hotspot_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ExtendCommentItemView", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ExtendCommentItemView", "mobMoreDiscussionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
