package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui;

import X.C09F7;
import X.C0XNL;
import X.C1008703qE;
import X.C959030axG;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchVTagSettings;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchDrawCircleVTagConfig;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagAnimMemoryLeakExp;
import com.ss.android.ugc.aweme.search.tag.listener.TagViewListener;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.ProductInfo;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.TagCoordination;
import com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.VSearchTagStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchTagView extends FrameLayout {
    public final ViewGroup a;
    public final SearchVTagInfo b;
    public final BreathingDotView c;
    public final BreathingDotView d;
    public final RemoteImageView e;
    public final TextView f;
    public Aweme g;
    public Fragment h;
    public View i;
    public Function0<Bitmap> j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public TagViewListener f12119m;
    public Float n;
    public Bitmap o;

    public final Aweme getAweme() {
        return this.g;
    }

    public final Bitmap getBitmap() {
        return this.o;
    }

    public final String getEnterFrom() {
        return this.k;
    }

    public final Fragment getFragment() {
        return this.h;
    }

    public final int getItemPlayTime() {
        return this.l;
    }

    public final Float getLastPauseTime() {
        return this.n;
    }

    public final ViewGroup getParentView() {
        return this.a;
    }

    public final Function0<Bitmap> getPhotoBitmap() {
        return this.j;
    }

    public final SearchVTagInfo getTagInfo() {
        return this.b;
    }

    public final TagViewListener getTagViewListener() {
        return this.f12119m;
    }

    public final View getVideoView() {
        return this.i;
    }

    public final void LIZIZ() {
        if (!((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        BreathingDotView breathingDotView = this.c;
        if (breathingDotView != null) {
            breathingDotView.LIZ();
        }
        BreathingDotView breathingDotView2 = this.d;
        if (breathingDotView2 != null) {
            breathingDotView2.LIZ();
        }
    }

    public final void LJI() {
        BreathingDotView breathingDotView;
        BreathingDotView breathingDotView2;
        if (!((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        BreathingDotView breathingDotView3 = this.c;
        if (breathingDotView3 != null && breathingDotView3.getVisibility() == 0 && (breathingDotView2 = this.c) != null) {
            breathingDotView2.LIZIZ();
        }
        BreathingDotView breathingDotView4 = this.d;
        if (breathingDotView4 != null && breathingDotView4.getVisibility() == 0 && (breathingDotView = this.d) != null) {
            breathingDotView.LIZIZ();
        }
    }

    public final String getTagCategory() {
        String str;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        SearchVTagInfo searchVTagInfo = this.b;
        if (searchVTagInfo != null && (map2 = searchVTagInfo.mobExtra) != null) {
            str = map2.get("tag_category");
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            SearchVTagInfo searchVTagInfo2 = this.b;
            if (searchVTagInfo2 == null || (map = searchVTagInfo2.mobExtra) == null || (str2 = map.get("tag_category")) == null) {
                return "";
            }
            return str2;
        }
        SearchVTagInfo searchVTagInfo3 = this.b;
        if (searchVTagInfo3 != null && searchVTagInfo3.isMovieTag()) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    public final String getSearchFromByTagInfo() {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        Map<String, String> map2;
        SearchVTagInfo searchVTagInfo = this.b;
        String str4 = null;
        if (searchVTagInfo != null && (map2 = searchVTagInfo.mobExtra) != null) {
            str = map2.get("enter_method");
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            SearchVTagInfo searchVTagInfo2 = this.b;
            if (searchVTagInfo2 == null || (map = searchVTagInfo2.mobExtra) == null || (str3 = map.get("enter_method")) == null) {
                return "";
            }
            return str3;
        }
        SearchVTagInfo searchVTagInfo3 = this.b;
        if (searchVTagInfo3 != null) {
            str2 = searchVTagInfo3.tagUid;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "search_same_item")) {
            return "pause_same_tag";
        }
        SearchVTagInfo searchVTagInfo4 = this.b;
        if (searchVTagInfo4 != null) {
            str4 = searchVTagInfo4.tagUid;
        }
        if (Intrinsics.areEqual(str4, "search_select_item")) {
            return "pause_draw_tag";
        }
        SearchVTagInfo searchVTagInfo5 = this.b;
        if (searchVTagInfo5 != null && searchVTagInfo5.isMovieTag()) {
            return "pause_movie_tag";
        }
        return "pause_tag_click";
    }

    public final void LIZ() {
        String str;
        String str2;
        RoundingParams roundingParams;
        ProductInfo productInfo;
        ProductInfo productInfo2;
        String str3;
        TextView textView = this.f;
        String str4 = null;
        if (textView != null) {
            SearchVTagInfo searchVTagInfo = this.b;
            if (searchVTagInfo != null) {
                str3 = searchVTagInfo.tagName;
            } else {
                str3 = null;
            }
            textView.setText(str3);
            textView.setMaxEms(SearchVTagSettings.INSTANCE.getSearchVTagSettingsData().LIZJ());
        }
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            SearchVTagInfo searchVTagInfo2 = this.b;
            if (searchVTagInfo2 != null) {
                str = searchVTagInfo2.tagType;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "text")) {
                FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08158d);
                return;
            }
            if (!Intrinsics.areEqual(str, "visual")) {
                return;
            }
            SearchVTagInfo searchVTagInfo3 = this.b;
            if (searchVTagInfo3 != null && (productInfo2 = searchVTagInfo3.productInfo) != null) {
                str2 = productInfo2.imageUrl;
            } else {
                str2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                try {
                    GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                    if (hierarchy == null || (roundingParams = hierarchy.getRoundingParams()) == null) {
                        roundingParams = new RoundingParams();
                    }
                    float f = (float) 0.57d;
                    roundingParams.setBorderWidth(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    roundingParams.setPadding(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    roundingParams.setCornersRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
                    remoteImageView.getHierarchy().setRoundingParams(roundingParams);
                    ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                    if (layoutParams != null) {
                        float f2 = 16;
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                        SearchVTagInfo searchVTagInfo4 = this.b;
                        if (searchVTagInfo4 != null && (productInfo = searchVTagInfo4.productInfo) != null) {
                            str4 = productInfo.imageUrl;
                        }
                        FrescoHelper.LJIILIIL(remoteImageView, str4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.sea336", "bu", "java/lang/Exception", ProfileManager.VERSION);
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08158e);
                    return;
                }
            }
            if (this.b.isDrawCircleTag()) {
                FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08748d);
            } else {
                FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08158e);
            }
        }
    }

    public final void LJ() {
        String strRelease;
        String str;
        String str2;
        String aid;
        String string;
        String str3;
        String string2;
        String str4;
        String groupId;
        String str5;
        Float f;
        String string3;
        TagCoordination tagCoordination;
        TagCoordination tagCoordination2;
        VSearchTagStruct vSearchTagStruct;
        String str6;
        SearchVTagInfo searchVTagInfo = this.b;
        String str7 = "";
        if (searchVTagInfo == null || (str6 = searchVTagInfo.tagType) == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str6);
            sb.append("_tag");
            strRelease = StringBuilderCache.release(sb);
        }
        TagViewListener tagViewListener = this.f12119m;
        if (tagViewListener != null) {
            tagViewListener.onSearchTagClick(this.b, this.g);
        }
        HashMap map = new HashMap();
        SearchVTagInfo searchVTagInfo2 = this.b;
        if (searchVTagInfo2 == null || (str = searchVTagInfo2.tagUid) == null) {
            str = "";
        }
        map.put("tag_uid", str);
        SearchVTagInfo searchVTagInfo3 = this.b;
        if (searchVTagInfo3 == null || (str2 = searchVTagInfo3.tagName) == null) {
            str2 = "";
        }
        map.put("reality_tag_name", str2);
        map.put("tag_type", strRelease);
        Aweme aweme = this.g;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        String str8 = this.k;
        if (str8 == null) {
            str8 = "";
        }
        map.put("enter_from", str8);
        Aweme aweme2 = this.g;
        if (aweme2 == null || (string = Integer.valueOf(aweme2.getAwemeType()).toString()) == null) {
            string = "";
        }
        map.put("aweme_type", string);
        Aweme aweme3 = this.g;
        if (aweme3 != null && (vSearchTagStruct = aweme3.vtagSearch) != null && vSearchTagStruct.defaultVtagEnable) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("group_intent", str3);
        Float f2 = this.n;
        if (f2 == null || (string2 = f2.toString()) == null) {
            string2 = "";
        }
        map.put("pause_time", string2);
        map.put("tag_category", getTagCategory());
        C09F7.LIZ(this.h, map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_tag_click", map, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "sendTagClickEvent", "()V", "0");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("words_source", "visual_pause_tag");
        SearchVTagInfo searchVTagInfo4 = this.b;
        if (searchVTagInfo4 == null || (str4 = searchVTagInfo4.tagName) == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("words_content", str4);
        String str9 = this.k;
        if (str9 == null) {
            str9 = "";
        }
        pairArr[2] = TuplesKt.to("search_position", str9);
        Aweme aweme4 = this.g;
        if (aweme4 == null || (groupId = aweme4.getGroupId()) == null) {
            groupId = "";
        }
        pairArr[3] = TuplesKt.to("enter_group_id", groupId);
        SearchVTagInfo searchVTagInfo5 = this.b;
        if (searchVTagInfo5 == null || (str5 = searchVTagInfo5.tagUid) == null) {
            str5 = "";
        }
        pairArr[4] = TuplesKt.to("group_id", str5);
        Float[] fArr = new Float[2];
        SearchVTagInfo searchVTagInfo6 = this.b;
        Float f3 = null;
        if (searchVTagInfo6 != null && (tagCoordination2 = searchVTagInfo6.tagCoordination) != null) {
            f = tagCoordination2.x;
        } else {
            f = null;
        }
        fArr[0] = f;
        if (searchVTagInfo6 != null && (tagCoordination = searchVTagInfo6.tagCoordination) != null) {
            f3 = tagCoordination.y;
        }
        fArr[1] = f3;
        pairArr[5] = TuplesKt.to("words_coordinate", CollectionsKt__CollectionsKt.listOf((Object[]) fArr).toString());
        Aweme aweme5 = this.g;
        if (aweme5 != null && (string3 = Integer.valueOf(aweme5.getAwemeType()).toString()) != null) {
            str7 = string3;
        }
        pairArr[6] = TuplesKt.to("aweme_type", str7);
        pairArr[7] = TuplesKt.to("tag_type", strRelease);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Aweme aweme6 = this.g;
        if (aweme6 != null && 68 == aweme6.getAwemeType()) {
            mapMutableMapOf.put("current_pic_num", String.valueOf(this.l));
        } else {
            mapMutableMapOf.put("request_time_ms", String.valueOf(this.l));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "sendTagClickEvent", "()V", "0");
    }

    public final void setAweme(Aweme aweme) {
        this.g = aweme;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.o = bitmap;
    }

    public final void setEnterFrom(String str) {
        this.k = str;
    }

    public final void setFragment(Fragment fragment) {
        this.h = fragment;
    }

    public final void setItemPlayTime(int i) {
        this.l = i;
    }

    public final void setLastPauseTime(Float f) {
        this.n = f;
    }

    public final void setPhotoBitmap(Function0<Bitmap> function0) {
        this.j = function0;
    }

    public final void setTagViewListener(TagViewListener tagViewListener) {
        this.f12119m = tagViewListener;
    }

    public final void setVideoView(View view) {
        this.i = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.sea336", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDotPosition(int i) {
        if (i != 0) {
            if (i != 1) {
                BreathingDotView breathingDotView = this.c;
                if (breathingDotView != null) {
                    breathingDotView.setVisibility(8);
                }
                BreathingDotView breathingDotView2 = this.d;
                if (breathingDotView2 != null) {
                    breathingDotView2.setVisibility(8);
                    return;
                }
                return;
            }
            BreathingDotView breathingDotView3 = this.c;
            if (breathingDotView3 != null) {
                breathingDotView3.setVisibility(8);
            }
            BreathingDotView breathingDotView4 = this.d;
            if (breathingDotView4 == null) {
                return;
            }
            breathingDotView4.setVisibility(0);
            return;
        }
        BreathingDotView breathingDotView5 = this.c;
        if (breathingDotView5 != null) {
            breathingDotView5.setVisibility(0);
        }
        BreathingDotView breathingDotView6 = this.d;
        if (breathingDotView6 == null) {
            return;
        }
        breathingDotView6.setVisibility(8);
    }

    public final void LIZJ(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Bitmap bitmapInvoke = null;
        if (!(getContext() instanceof FragmentActivity)) {
            callback.invoke(null);
            return;
        }
        Aweme aweme = this.g;
        if (aweme != null && aweme.isMultiImage()) {
            Function0<Bitmap> function0 = this.j;
            if (function0 != null) {
                bitmapInvoke = function0.invoke();
            }
            this.o = bitmapInvoke;
            callback.invoke(bitmapInvoke);
            return;
        }
        FeedVideoSnapshotUtils.LIZ(this.i, this.k, getSearchFromByTagInfo(), true, null, null, new ALambdaS602S0200000_26(this, (SearchTagView) callback, (Function1<? super Bitmap, Unit>) 11));
    }

    public final void LJFF(Float f) {
        String strRelease;
        String str;
        String str2;
        String aid;
        String string;
        String str3;
        String string2;
        String str4;
        String groupId;
        String str5;
        Float f2;
        String string3;
        TagCoordination tagCoordination;
        TagCoordination tagCoordination2;
        VSearchTagStruct vSearchTagStruct;
        String str6;
        this.n = f;
        SearchVTagInfo searchVTagInfo = this.b;
        String str7 = "";
        if (searchVTagInfo == null || (str6 = searchVTagInfo.tagType) == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str6);
            sb.append("_tag");
            strRelease = StringBuilderCache.release(sb);
        }
        TagViewListener tagViewListener = this.f12119m;
        if (tagViewListener != null) {
            tagViewListener.onSearchTagShow(this.b, this.g);
        }
        HashMap map = new HashMap();
        SearchVTagInfo searchVTagInfo2 = this.b;
        if (searchVTagInfo2 == null || (str = searchVTagInfo2.tagUid) == null) {
            str = "";
        }
        map.put("tag_uid", str);
        SearchVTagInfo searchVTagInfo3 = this.b;
        if (searchVTagInfo3 == null || (str2 = searchVTagInfo3.tagName) == null) {
            str2 = "";
        }
        map.put("reality_tag_name", str2);
        map.put("tag_type", strRelease);
        Aweme aweme = this.g;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        String str8 = this.k;
        if (str8 == null) {
            str8 = "";
        }
        map.put("enter_from", str8);
        Aweme aweme2 = this.g;
        if (aweme2 == null || (string = Integer.valueOf(aweme2.getAwemeType()).toString()) == null) {
            string = "";
        }
        map.put("aweme_type", string);
        Aweme aweme3 = this.g;
        if (aweme3 != null && (vSearchTagStruct = aweme3.vtagSearch) != null && vSearchTagStruct.defaultVtagEnable) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("group_intent", str3);
        Float f3 = this.n;
        if (f3 == null || (string2 = f3.toString()) == null) {
            string2 = "";
        }
        map.put("pause_time", string2);
        map.put("tag_category", getTagCategory());
        C09F7.LIZ(this.h, map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_tag_show", map, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "sendTagShowEvent", "(Ljava/lang/Float;)V", "0");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("words_source", "visual_pause_tag");
        SearchVTagInfo searchVTagInfo4 = this.b;
        if (searchVTagInfo4 == null || (str4 = searchVTagInfo4.tagName) == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("words_content", str4);
        String str9 = this.k;
        if (str9 == null) {
            str9 = "";
        }
        pairArr[2] = TuplesKt.to("search_position", str9);
        Aweme aweme4 = this.g;
        if (aweme4 == null || (groupId = aweme4.getGroupId()) == null) {
            groupId = "";
        }
        pairArr[3] = TuplesKt.to("enter_group_id", groupId);
        SearchVTagInfo searchVTagInfo5 = this.b;
        if (searchVTagInfo5 == null || (str5 = searchVTagInfo5.tagUid) == null) {
            str5 = "";
        }
        pairArr[4] = TuplesKt.to("group_id", str5);
        Float[] fArr = new Float[2];
        SearchVTagInfo searchVTagInfo6 = this.b;
        Float f4 = null;
        if (searchVTagInfo6 != null && (tagCoordination2 = searchVTagInfo6.tagCoordination) != null) {
            f2 = tagCoordination2.x;
        } else {
            f2 = null;
        }
        fArr[0] = f2;
        if (searchVTagInfo6 != null && (tagCoordination = searchVTagInfo6.tagCoordination) != null) {
            f4 = tagCoordination.y;
        }
        fArr[1] = f4;
        pairArr[5] = TuplesKt.to("words_coordinate", CollectionsKt__CollectionsKt.listOf((Object[]) fArr).toString());
        Aweme aweme5 = this.g;
        if (aweme5 != null && (string3 = Integer.valueOf(aweme5.getAwemeType()).toString()) != null) {
            str7 = string3;
        }
        pairArr[6] = TuplesKt.to("aweme_type", str7);
        pairArr[7] = TuplesKt.to("tag_type", strRelease);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Aweme aweme6 = this.g;
        if (aweme6 != null && 68 == aweme6.getAwemeType()) {
            mapMutableMapOf.put("current_pic_num", String.valueOf(this.l));
        } else {
            mapMutableMapOf.put("request_time_ms", String.valueOf(this.l));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "sendTagShowEvent", "(Ljava/lang/Float;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r11, android.graphics.Bitmap r13) {
        /*
            r10 = this;
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            r8.element = r13
            com.ss.android.ugc.aweme.search.ISearchService$Companion r0 = com.ss.android.ugc.aweme.search.ISearchService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ISearchService r0 = com.ss.android.ugc.aweme.search.ISearchService.Companion.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService r0 = r0.LLZILL()
            if (r0 == 0) goto L99
            boolean r1 = r0.isVisualSearchBmpPreviewOptOpen()
            r0 = 1
            if (r1 != r0) goto L99
        L20:
            r1 = 0
            r5 = r10
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo r0 = r5.b
            if (r0 == 0) goto L2a
            java.lang.String r1 = r0.tagUid
        L2a:
            java.lang.String r0 = "search_select_item"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.g
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 != 0) goto L6b
            T r3 = r8.element
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            if (r3 == 0) goto L6b
            android.content.Context r0 = r5.getContext()
            int r2 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            int r0 = r3.getWidth()
            if (r0 <= 0) goto L6b
            int r0 = r3.getHeight()
            if (r0 <= 0) goto L6b
            int r0 = r3.getWidth()
            if (r0 <= r2) goto L6b
            int r0 = r3.getWidth()
            int r0 = r0 - r2
            int r1 = r0 / 2
            int r0 = r3.getHeight()
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r3, r1, r4, r2, r0)
            r8.element = r0
        L6b:
            android.content.Context r4 = r5.getContext()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L9b
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto L9b
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService$Companion r1 = com.ss.android.ugc.aweme.framework.services.dyext.AsyncService.Companion
            java.lang.Class<com.ss.android.ugc.aweme.search.ISearchService> r0 = com.ss.android.ugc.aweme.search.ISearchService.class
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r0 = r1.from(r0)
            r0.withDialog(r4)
            kotlin.jvm.internal.ALambdaS17S0300100_26 r3 = new kotlin.jvm.internal.ALambdaS17S0300100_26
            r9 = 1
            r6 = r11
            r3.<init>(r4, r5, r6, r8, r9)
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult r1 = r0.execute(r3)
            r0 = 524(0x20c, float:7.34E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r0
            r1.onFailure(r0)
            return
        L99:
            r0 = 0
            goto L20
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView.LIZLLL(long, android.graphics.Bitmap):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTagView(Context context, ViewGroup parentView, SearchVTagInfo tagInfo) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        this.a = parentView;
        this.b = tagInfo;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09bb, this, true);
        this.c = (BreathingDotView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_8_res_0x7f0a1343);
        this.d = (BreathingDotView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_9_res_0x7f0a1344);
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xgq);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xgs);
        this.f = textView;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xgp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS63S0100000_26(this, 55));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.05e1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1442605e1.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Type inference failed for: r2v6, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
            public static boolean LIZ(ViewOnLongClickListenerC1442605e1 viewOnLongClickListenerC1442605e1, View view) {
                String aid;
                String simpleName;
                FragmentActivity fragmentActivity = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1442605e1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.SearchTagView$2", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                SearchTagView searchTagView = viewOnLongClickListenerC1442605e1.a;
                Context context2 = searchTagView.getContext();
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                }
                if (fragmentActivity != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Context context3 = searchTagView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context3, 0);
                    duxInfoPanelView.setMinimumHeight(-1);
                    ViewGroup.LayoutParams layoutParams = duxInfoPanelView.getLayoutParams();
                    if (layoutParams != null) {
                        duxInfoPanelView.setMinHeight(-1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxInfoPanelView, layoutParams);
                        Context context4 = duxInfoPanelView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context4, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(objectRef, searchTagView, 928);
                        duxInfoPanelDoubleBtnActionView.configLeftBtn(ResUtilKt.getString(R.string.__res_0x7f111c22), new ACListenerS16S0200000_2(objectRef, searchTagView, 927));
                        duxInfoPanelDoubleBtnActionView.configRightBtn(ResUtilKt.getString(R.string.__res_0x7f111c23), aCListenerS16S0200000_2);
                        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                        duxInfoPanelView.getTopBannerView().setImageResource(R.drawable.__res_0x7f08158b);
                        duxInfoPanelView.setTitle(ResUtilKt.getString(R.string.__res_0x7f111c25));
                        duxInfoPanelView.setDesc(ResUtilKt.getString(R.string.__res_0x7f111c24));
                        Context context5 = searchTagView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context5, null, null, false, false, 30, null);
                        basicPanelDefaultHeader.switchToBlackIconStyle();
                        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 3692));
                        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                        builder.content(duxInfoPanelView);
                        builder.header(basicPanelDefaultHeader);
                        ?? Build = builder.build();
                        objectRef.element = Build;
                        String str = "";
                        Build.show(fragmentActivity.getSupportFragmentManager(), "");
                        HashMap map = new HashMap();
                        Aweme aweme = searchTagView.g;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        map.put("group_id", aid);
                        String str2 = searchTagView.k;
                        if (str2 != null) {
                            str = str2;
                        }
                        map.put("enter_from", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("tag_board_show", map, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "doOnLongClick", "()V", "0");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (tagInfo.isDrawCircleTag() && ((C959030axG) SearchDrawCircleVTagConfig.LIZIZ.getValue()).LIZ()) {
            ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
                }
            }
            if (imageView != null) {
                C1008703qE.LIZ(imageView, R.drawable.__res_0x7f08302a, Integer.valueOf(R.color.white));
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 != null) {
                    float f = 10;
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                imageView.setClickable(true);
                float f2 = 6;
                float f3 = 16;
                ViewExtensionsKt.LIZLLL(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS39S0200000_26(imageView, this, 23));
                imageView.requestLayout();
            }
        }
    }
}
