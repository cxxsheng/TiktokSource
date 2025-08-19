package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.C041T;
import X.C08XZ;
import X.C0XNL;
import X.C1001050c32;
import X.C1002310c54;
import X.C1015880cQx;
import X.C1279410jI0;
import X.C1299540joT;
import X.C12ZW;
import X.C1313004yD;
import X.C16F9;
import X.C16FA;
import X.C16FC;
import X.C16FD;
import X.C16FK;
import X.C16FQ;
import X.C16FU;
import X.C16FW;
import X.C1909120zff;
import X.C1909360zg3;
import X.C1910320zhb;
import X.C1914620zoX;
import X.C1914650zoa;
import X.C1EBH;
import X.C1HGI;
import X.C1IWM;
import X.C2226408h9;
import X.C2227308hI;
import X.C2320308wI;
import X.C895903Vi;
import X.InterfaceC1036180cxh;
import X.InterfaceC1917140zsb;
import X.RunnableC20602415cp;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AComparatorS72S0000000_19;
import Y.AComparatorS804S0100000_23;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.RateDiggHint;
import com.ss.android.ugc.aweme.poi.model.feed.ContentExtra;
import com.ss.android.ugc.aweme.poi.model.feed.ContentParams;
import com.ss.android.ugc.aweme.poi.model.feed.HighQualityTag;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAvatarFrameStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItemType;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcReplyInfo;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTagType;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.RecFood;
import com.ss.android.ugc.aweme.poi.model.feed.RecFoodsDetailGroup;
import com.ss.android.ugc.aweme.poi.model.feed.ReplyGroup;
import com.ss.android.ugc.aweme.poi.model.feed.SameUserRate;
import com.ss.android.ugc.aweme.poi.model.feed.Staffs;
import com.ss.android.ugc.aweme.poi.model.feed.UserInfo;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaScene;
import com.ss.android.ugc.aweme.poi.player.entity.PoiVideoStyle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ugc.model.OperationType;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.ui.RatePhotosView;
import com.ss.android.ugc.aweme.poi.ugc.ui.RateRecommendDish;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiMerchantReplyView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiUgcFlowFeedView extends BaseDitoView<C1909120zff> implements InterfaceC1917140zsb {
    public LinearLayout A;
    public DmtTextView B;
    public DmtTextView C;
    public DmtTextView D;
    public View E;
    public LinearLayout F;
    public DmtTextView G;
    public PoiUgcCellTagView H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f11435J;
    public PoiBundle K;
    public PoiDetail L;
    public C1909360zg3 M;
    public C08XZ N;

    /* renamed from: O, reason: collision with root package name */
    public C2226408h9 f11436O;
    public final Function0<Unit> P;
    public Integer Q;
    public final C16FA R;
    public boolean S;
    public int T;
    public Aweme U;
    public boolean V;
    public DuxPopover W;
    public Map<Integer, View> v;
    public FrameLayout w;
    public HorizontalScrollView x;
    public LinearLayout y;
    public LinearLayout z;

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIJ() {
        return this.V;
    }

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIZI() {
        return this.S;
    }

    @Override // X.InterfaceC1917140zsb
    public Aweme getAweme() {
        return this.U;
    }

    @Override // X.InterfaceC1917140zsb
    public int getStatus() {
        return this.T;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public View getBackgroundContainer() {
        return LJJJJZI(R.id.apg);
    }

    private final C16FC getUgcMobInfoManager() {
        return (C16FC) getDitoViewModel().z.get("ugc_mob_info_manager");
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIJ() {
        ((PoiFeedVideoView) LJJJJZI(R.id._4bi_res_0x7f0ac4e6)).LJI();
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJ() {
        p shareInfo = ((PoiFeedVideoView) LJJJJZI(R.id._4bi_res_0x7f0ac4e6)).getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIIIZZ("");
        }
    }

    @Override // X.InterfaceC1917140zsb
    public int getItemPosition() {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        C1909120zff model = getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        Integer numLJJLJLI = LJJLJLI(poiUgcFeedItemLIZJ);
        if (numLJJLJLI != null) {
            return numLJJLJLI.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getLocation() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], getWidth() + i, iArr[1] + getHeight());
    }

    private final Set<String> getInstantUniqueIdSet() {
        Set<String> set;
        Object obj = getDitoViewModel().z.get("instantUniqueIdSet");
        if (!TypeIntrinsics.isMutableSet(obj) || (set = (Set) obj) == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            getDitoViewModel().z.put("instantUniqueIdSet", linkedHashSet);
            return linkedHashSet;
        }
        return set;
    }

    private final Set<String> getUniqueIdSet() {
        Set<String> set;
        Object obj = getDitoViewModel().z.get("uniqueIdSet");
        if (!TypeIntrinsics.isMutableSet(obj) || (set = (Set) obj) == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            getDitoViewModel().z.put("uniqueIdSet", linkedHashSet);
            return linkedHashSet;
        }
        return set;
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getPlayerLocation() {
        if (LJJJJZI(R.id._4az_res_0x7f0ac4cf).getVisibility() == 8) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJJJJZI(R.id._4bi_res_0x7f0ac4e6), iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], LJJJJZI(R.id._4bi_res_0x7f0ac4e6).getWidth() + i, iArr[1] + LJJJJZI(R.id._4bi_res_0x7f0ac4e6).getHeight());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        ((PoiFeedVideoView) LJJJJZI(R.id._4bi_res_0x7f0ac4e6)).LJI();
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC20602415cp(this.P));
        EventBusWrapper.unregister(this);
        CopyOnWriteArrayList<C16FU> copyOnWriteArrayList = C16FK.LIZ;
        C16FA listener = this.R;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C16FK.LIZ.remove(listener);
    }

    private final View getContainerView() throws Throwable {
        int i;
        C1299540joT c1299540joT;
        C1909360zg3 c1909360zg3 = this.M;
        if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
            C1909360zg3 c1909360zg32 = this.M;
            if (c1909360zg32 != null && c1909360zg32.LIZJ()) {
                i = R.layout.__res_0x7f0d28d1;
            } else {
                i = R.layout.__res_0x7f0d28cf;
            }
        } else {
            PoiBundle poiBundle = this.K;
            if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue() && !C1914620zoX.LIZ()) {
                i = R.layout.__res_0x7f0d28d0;
            } else {
                i = R.layout.__res_0x7f0d28ce;
            }
        }
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && (aBManager.getIntValue(true, "poi_ugc_rate_list_optimize", 31744, 63) & 2) != 0 && 1 != 0) {
            Object obj = getDitoViewModel().z.get("inflater_manager");
            if ((obj instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZ = c1299540joT.LIZ(context, i, this);
                if (viewLIZ != null) {
                    return viewLIZ;
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJLJJLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int width = ((LJJJJZI(R.id.f56).getWidth() + DimensUtilKt.getDp(20)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(6);
        int height = ((LJJJJZI(R.id.f56).getHeight() + DimensUtilKt.getDp(14)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(10) + DimensUtilKt.getDp(10);
        ViewGroup.LayoutParams layoutParams = LJJJJZI(R.id.f59).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = width;
                marginLayoutParams.height = height;
                marginLayoutParams.topMargin = (LJJJJZI(R.id.f56).getTop() - DimensUtilKt.getDp(3)) - DimensUtilKt.getDp(10);
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJJJZI(R.id.f59), marginLayoutParams);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJZ() {
        boolean z;
        String string;
        boolean z2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        List<PoiUgcReplyInfo> replys;
        final PoiUgcReplyInfo poiUgcReplyInfo;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        List<PoiUgcReplyInfo> replys2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        PoiUgcFeedItem poiUgcFeedItemLIZJ6;
        PoiUgcFeedItem poiUgcFeedItemLIZJ7;
        C16FC ugcMobInfoManager;
        PoiUgcFeedItem poiUgcFeedItemLIZJ8;
        Long itemId;
        String string2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ9;
        Long itemId2;
        C1909120zff model;
        DitoViewModel ditoViewModel;
        DitoPageInfo ditoPageInfo;
        Map<String, Object> data;
        Object obj;
        Number number;
        PoiUgcFeedItem poiUgcFeedItemLIZJ10;
        super.LJJJJZ();
        Object obj2 = getDitoViewModel().z.get("has_user_scroll");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj2, bool)) {
            return;
        }
        PoiBundle poiBundle = this.K;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue()) {
            z = true;
        } else {
            z = false;
        }
        PoiUgcFeedItem poiUgcFeedItemLIZJ11 = null;
        if (z && !Intrinsics.areEqual(getDitoViewModel().z.get("has_send_ugc_nps_open"), bool) && (model = getModel()) != null && (ditoViewModel = model.LIZ) != null && (ditoPageInfo = ditoViewModel.f) != null && (data = ditoPageInfo.getData()) != null && (obj = data.get("survey_position")) != null && (obj instanceof Number) && (number = (Number) obj) != null) {
            int iIntValue = number.intValue();
            C1909120zff model2 = getModel();
            if (model2 != null) {
                poiUgcFeedItemLIZJ10 = model2.LIZJ();
            } else {
                poiUgcFeedItemLIZJ10 = null;
            }
            Integer numLJJLJLI = LJJLJLI(poiUgcFeedItemLIZJ10);
            int i = iIntValue - 1;
            if (numLJJLJLI != null && numLJJLJLI.intValue() == i) {
                getDataCenter().LJJJJZ(1, "ugc_nps_open").setValue(new JSONObject());
                getDitoViewModel().z.put("has_send_ugc_nps_open", bool);
            }
        }
        getDitoViewModel().z.put("isSlideDownReportOpen", bool);
        Set<String> uniqueIdSet = getUniqueIdSet();
        C1909120zff model3 = getModel();
        String str = "";
        if (model3 == null || (poiUgcFeedItemLIZJ9 = model3.LIZJ()) == null || (itemId2 = poiUgcFeedItemLIZJ9.getItemId()) == null || (string = itemId2.toString()) == null) {
            string = "";
        }
        if (uniqueIdSet.contains(string)) {
            return;
        }
        Set<String> uniqueIdSet2 = getUniqueIdSet();
        C1909120zff model4 = getModel();
        if (model4 != null && (poiUgcFeedItemLIZJ8 = model4.LIZJ()) != null && (itemId = poiUgcFeedItemLIZJ8.getItemId()) != null && (string2 = itemId.toString()) != null) {
            str = string2;
        }
        uniqueIdSet2.add(str);
        C1909120zff model5 = getModel();
        if (model5 != null && (poiUgcFeedItemLIZJ7 = model5.LIZJ()) != null && (ugcMobInfoManager = getUgcMobInfoManager()) != null) {
            ugcMobInfoManager.LIZ(poiUgcFeedItemLIZJ7);
        }
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(AFLambdaS401S0000000_42.get$arr$(80));
        C1909120zff model6 = getModel();
        if (model6 != null && (poiUgcFeedItemLIZJ6 = model6.LIZJ()) != null && poiUgcFeedItemLIZJ6.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c9108.d");
            C1909120zff model7 = getModel();
            if (model7 != null) {
                poiUgcFeedItemLIZJ4 = model7.LIZJ();
            } else {
                poiUgcFeedItemLIZJ4 = null;
            }
            sb.append(LJJLJLI(poiUgcFeedItemLIZJ4));
            sb.append("_content");
            C1015880cQx.LIZ(c1015880cQxLIZIZ, this, StringBuilderCache.release(sb), false, false, 24);
            C1909120zff model8 = getModel();
            if (model8 != null) {
                poiUgcFeedItemLIZJ5 = model8.LIZJ();
            } else {
                poiUgcFeedItemLIZJ5 = null;
            }
            Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ5).builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1015880cQxLIZIZ.LJ("show_poi_comment_content", mapBuilder);
        } else {
            C1909120zff model9 = getModel();
            if (model9 != null) {
                poiUgcFeedItemLIZJ = model9.LIZJ();
            } else {
                poiUgcFeedItemLIZJ = null;
            }
            Map<String, String> mapBuilder2 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1015880cQxLIZIZ.LIZLLL("show_poi_comment_content_other", mapBuilder2);
        }
        C1909120zff model10 = getModel();
        if (model10 != null && (poiUgcFeedItemLIZJ2 = model10.LIZJ()) != null && (replys = poiUgcFeedItemLIZJ2.getReplys()) != null && !replys.isEmpty()) {
            C1909120zff model11 = getModel();
            if (model11 != null && (poiUgcFeedItemLIZJ3 = model11.LIZJ()) != null && (replys2 = poiUgcFeedItemLIZJ3.getReplys()) != null) {
                poiUgcReplyInfo = replys2.get(0);
            } else {
                poiUgcReplyInfo = null;
            }
            Map<String, String> mapBuilder3 = LJJLIIIJLJLI(poiUgcReplyInfo).builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
            C1002310c54.LIZJ("show_merchant_reply_content", mapBuilder3);
            TimonTransmit.android_view_View_post(LJJJJZI(R.id.qr4), new Runnable() { // from class: X.08Xa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Long itemId3;
                    int i2;
                    PoiUgcFeedItem poiUgcFeedItemLIZJ12;
                    LinearLayout linearLayout = ((PoiMerchantReplyView) this.a.LJJJJZI(R.id.qr4)).b;
                    if (linearLayout != null && linearLayout.getVisibility() == 0) {
                        EventMapBuilder eventMapBuilderLJJLIIIJLJLI = this.a.LJJLIIIJLJLI(poiUgcReplyInfo);
                        Resources resources = this.a.getContext().getResources();
                        C1909120zff model12 = this.a.getModel();
                        Long lValueOf = null;
                        if (model12 != null && (poiUgcFeedItemLIZJ12 = model12.LIZJ()) != null) {
                            itemId3 = poiUgcFeedItemLIZJ12.getItemId();
                        } else {
                            itemId3 = null;
                        }
                        PoiBundle poiBundle2 = this.a.K;
                        if (poiBundle2 != null) {
                            lValueOf = Long.valueOf(poiBundle2.replyCommentId);
                        }
                        if (Intrinsics.areEqual(itemId3, lValueOf)) {
                            i2 = R.string.__res_0x7f1169ac;
                        } else {
                            i2 = R.string.__res_0x7f1169aa;
                        }
                        eventMapBuilderLJJLIIIJLJLI.appendParam("status", resources.getString(i2));
                        Map<String, String> mapBuilder4 = eventMapBuilderLJJLIIIJLJLI.builder();
                        Intrinsics.checkNotNull(mapBuilder4);
                        C1002310c54.LIZJ("show_merchant_reply_content_more", mapBuilder4);
                    }
                }
            });
        }
        C1909120zff model12 = getModel();
        if (model12 != null) {
            poiUgcFeedItemLIZJ11 = model12.LIZJ();
        }
        Integer numLJJLJLI2 = LJJLJLI(poiUgcFeedItemLIZJ11);
        if (numLJJLJLI2 != null && numLJJLJLI2.intValue() == 4) {
            getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").setValue(new JSONObject());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014c A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001b, B:9:0x001f, B:11:0x0023, B:12:0x002e, B:14:0x0032, B:16:0x003c, B:17:0x0040, B:19:0x0044, B:32:0x0067, B:34:0x006f, B:36:0x0077, B:38:0x007d, B:40:0x0083, B:41:0x0087, B:42:0x008b, B:44:0x0091, B:46:0x009b, B:47:0x009f, B:49:0x00a3, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:58:0x00bd, B:60:0x00d5, B:61:0x00d9, B:63:0x00dd, B:71:0x00ef, B:72:0x00f3, B:74:0x00fb, B:76:0x0103, B:77:0x0107, B:87:0x011a, B:88:0x011e, B:90:0x0126, B:92:0x012e, B:93:0x0132, B:95:0x0138, B:97:0x013e, B:98:0x0142, B:99:0x0146, B:101:0x014c, B:102:0x0150, B:104:0x0154, B:114:0x0171, B:115:0x0173, B:117:0x0179, B:119:0x0181, B:121:0x0189, B:124:0x0190, B:125:0x0193, B:127:0x0199, B:106:0x0159, B:108:0x0160, B:109:0x0165, B:66:0x00e4, B:29:0x0059, B:31:0x0062, B:30:0x005e), top: B:203:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0154 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001b, B:9:0x001f, B:11:0x0023, B:12:0x002e, B:14:0x0032, B:16:0x003c, B:17:0x0040, B:19:0x0044, B:32:0x0067, B:34:0x006f, B:36:0x0077, B:38:0x007d, B:40:0x0083, B:41:0x0087, B:42:0x008b, B:44:0x0091, B:46:0x009b, B:47:0x009f, B:49:0x00a3, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:58:0x00bd, B:60:0x00d5, B:61:0x00d9, B:63:0x00dd, B:71:0x00ef, B:72:0x00f3, B:74:0x00fb, B:76:0x0103, B:77:0x0107, B:87:0x011a, B:88:0x011e, B:90:0x0126, B:92:0x012e, B:93:0x0132, B:95:0x0138, B:97:0x013e, B:98:0x0142, B:99:0x0146, B:101:0x014c, B:102:0x0150, B:104:0x0154, B:114:0x0171, B:115:0x0173, B:117:0x0179, B:119:0x0181, B:121:0x0189, B:124:0x0190, B:125:0x0193, B:127:0x0199, B:106:0x0159, B:108:0x0160, B:109:0x0165, B:66:0x00e4, B:29:0x0059, B:31:0x0062, B:30:0x005e), top: B:203:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0179 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001b, B:9:0x001f, B:11:0x0023, B:12:0x002e, B:14:0x0032, B:16:0x003c, B:17:0x0040, B:19:0x0044, B:32:0x0067, B:34:0x006f, B:36:0x0077, B:38:0x007d, B:40:0x0083, B:41:0x0087, B:42:0x008b, B:44:0x0091, B:46:0x009b, B:47:0x009f, B:49:0x00a3, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:58:0x00bd, B:60:0x00d5, B:61:0x00d9, B:63:0x00dd, B:71:0x00ef, B:72:0x00f3, B:74:0x00fb, B:76:0x0103, B:77:0x0107, B:87:0x011a, B:88:0x011e, B:90:0x0126, B:92:0x012e, B:93:0x0132, B:95:0x0138, B:97:0x013e, B:98:0x0142, B:99:0x0146, B:101:0x014c, B:102:0x0150, B:104:0x0154, B:114:0x0171, B:115:0x0173, B:117:0x0179, B:119:0x0181, B:121:0x0189, B:124:0x0190, B:125:0x0193, B:127:0x0199, B:106:0x0159, B:108:0x0160, B:109:0x0165, B:66:0x00e4, B:29:0x0059, B:31:0x0062, B:30:0x005e), top: B:203:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0199 A[Catch: Exception -> 0x019d, TRY_LEAVE, TryCatch #0 {Exception -> 0x019d, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001b, B:9:0x001f, B:11:0x0023, B:12:0x002e, B:14:0x0032, B:16:0x003c, B:17:0x0040, B:19:0x0044, B:32:0x0067, B:34:0x006f, B:36:0x0077, B:38:0x007d, B:40:0x0083, B:41:0x0087, B:42:0x008b, B:44:0x0091, B:46:0x009b, B:47:0x009f, B:49:0x00a3, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:58:0x00bd, B:60:0x00d5, B:61:0x00d9, B:63:0x00dd, B:71:0x00ef, B:72:0x00f3, B:74:0x00fb, B:76:0x0103, B:77:0x0107, B:87:0x011a, B:88:0x011e, B:90:0x0126, B:92:0x012e, B:93:0x0132, B:95:0x0138, B:97:0x013e, B:98:0x0142, B:99:0x0146, B:101:0x014c, B:102:0x0150, B:104:0x0154, B:114:0x0171, B:115:0x0173, B:117:0x0179, B:119:0x0181, B:121:0x0189, B:124:0x0190, B:125:0x0193, B:127:0x0199, B:106:0x0159, B:108:0x0160, B:109:0x0165, B:66:0x00e4, B:29:0x0059, B:31:0x0062, B:30:0x005e), top: B:203:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0138 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001b, B:9:0x001f, B:11:0x0023, B:12:0x002e, B:14:0x0032, B:16:0x003c, B:17:0x0040, B:19:0x0044, B:32:0x0067, B:34:0x006f, B:36:0x0077, B:38:0x007d, B:40:0x0083, B:41:0x0087, B:42:0x008b, B:44:0x0091, B:46:0x009b, B:47:0x009f, B:49:0x00a3, B:51:0x00af, B:53:0x00b3, B:55:0x00b7, B:58:0x00bd, B:60:0x00d5, B:61:0x00d9, B:63:0x00dd, B:71:0x00ef, B:72:0x00f3, B:74:0x00fb, B:76:0x0103, B:77:0x0107, B:87:0x011a, B:88:0x011e, B:90:0x0126, B:92:0x012e, B:93:0x0132, B:95:0x0138, B:97:0x013e, B:98:0x0142, B:99:0x0146, B:101:0x014c, B:102:0x0150, B:104:0x0154, B:114:0x0171, B:115:0x0173, B:117:0x0179, B:119:0x0181, B:121:0x0189, B:124:0x0190, B:125:0x0193, B:127:0x0199, B:106:0x0159, B:108:0x0160, B:109:0x0165, B:66:0x00e4, B:29:0x0059, B:31:0x0062, B:30:0x005e), top: B:203:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL() {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJJLIIL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLLLLLLLZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJLIIIJLLLLLLLZ():void");
    }

    public final DuxPopover LJLILLLLZI() {
        Activity activity;
        boolean z;
        String hintText;
        RateDiggHint rateDiggHint;
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        View viewLJJJJZI = LJJJJZI(R.id.f59);
        if (viewLJJJJZI != null) {
            viewLJJJJZI.setVisibility(0);
        }
        LJLJJLL();
        int width = ((LJJJJZI(R.id.f56).getWidth() + DimensUtilKt.getDp(20)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(6);
        int height = ((LJJJJZI(R.id.f56).getHeight() + DimensUtilKt.getDp(14)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(10) + DimensUtilKt.getDp(10);
        LJJJJZI(R.id.f59).setPadding(0, DimensUtilKt.getDp(10), DimensUtilKt.getDp(6), DimensUtilKt.getDp(10));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        RectF rectF = new RectF(0.0f, DimensUtilKt.getDp(10), (LJJJJZI(R.id.f56).getWidth() + DimensUtilKt.getDp(20)) - DimensUtilKt.getDp(8), ((LJJJJZI(R.id.f56).getHeight() + DimensUtilKt.getDp(14)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(10));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStrokeWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setShadowLayer(DimensUtilKt.getDp(8), DimensUtilKt.getDp(4), DimensUtilKt.getDp(2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000"));
        canvas.drawRoundRect(rectF, DimensUtilKt.getDp(60), DimensUtilKt.getDp(60), paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        C08XZ c08xz = this.N;
        if (c08xz != null && c08xz.LIZ != 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJJJJZI(R.id.f59).setBackground(bitmapDrawable);
            LJJJJZI(R.id.f5__res_0x7f0a2bc3).setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(336)));
        }
        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
        builder.setUseDefaultView(true);
        builder.setNeedArrow(true);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D9000000"));
        PoiDetail poiDetail = this.L;
        if (poiDetail == null || (rateDiggHint = poiDetail.getRateDiggHint()) == null || (hintText = rateDiggHint.getHintText()) == null) {
            hintText = "评价有用吗？点反馈帮助更多人";
        }
        builder.setBubbleText(hintText);
        builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
        builder.showAsDropDown(true);
        builder.setOutSideTouchable(false);
        builder.LJJIJLIJ = true;
        builder.setLayoutClickable(false);
        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.15ZX
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Keva repo = Keva.getRepo("poi_repo");
                if (repo != null) {
                    repo.storeBoolean("has_show_digg_tip", true);
                }
                PoiUgcFlowFeedView poiUgcFlowFeedView = this.LIZ;
                C1909120zff model = poiUgcFlowFeedView.getModel();
                if (model != null) {
                    poiUgcFeedItemLIZJ = model.LIZJ();
                } else {
                    poiUgcFeedItemLIZJ = null;
                }
                EventMapBuilder eventMapBuilderLJJLIIIJJIZ = poiUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ);
                eventMapBuilderLJJLIIIJJIZ.appendParam("comment_pic_status", "rate");
                Map<String, String> mapBuilder = eventMapBuilderLJJLIIIJJIZ.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_poi_comment_click_hint", mapBuilder);
            }
        };
        builder.getClass();
        builder.LJIJJLI = interfaceC1036180cxh;
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.16FV
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                View viewLJJJJZI2 = this.LIZ.LJJJJZI(R.id.f59);
                if (viewLJJJJZI2 != null) {
                    viewLJJJJZI2.setVisibility(8);
                }
                this.LIZ.LJLIIL("auto_disappear", "rate");
            }
        });
        DuxPopover duxPopoverBuild = builder.build();
        duxPopoverBuild.show(LJJJJZI(R.id.f5__res_0x7f0a2bc3), 80, false, (duxPopoverBuild.getMeasuredWidth() - r3) + (r3 / 2), (((LJJJJZI(R.id.f56).getWidth() + DimensUtilKt.getDp(20)) - DimensUtilKt.getDp(8)) + DimensUtilKt.getDp(6)) - duxPopoverBuild.getMeasuredWidth(), DimensUtilKt.getDp(6));
        this.W = duxPopoverBuild;
        return duxPopoverBuild;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        C2226408h9 c2226408h9;
        PoiBundle poiBundle;
        C1909360zg3 c1909360zg3;
        C08XZ c08xz;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Integer numValueOf;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        Integer numValueOf2;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("skin_style");
        PoiDetail poiDetail = null;
        if (obj instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj;
        } else {
            c2226408h9 = null;
        }
        this.f11436O = c2226408h9;
        Object obj2 = getDitoViewModel().z.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.K = poiBundle;
        if (!getDitoViewModel().z.contains("poi_ugc_sub_score_opt_experiment")) {
            C1909360zg3 c1909360zg32 = new C1909360zg3();
            this.M = c1909360zg32;
            c1909360zg32.LIZLLL((C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("ugc_feeds"));
            ConcurrentHashMap<String, Object> concurrentHashMap = getDitoViewModel().z;
            C1909360zg3 c1909360zg33 = this.M;
            Intrinsics.checkNotNull(c1909360zg33);
            concurrentHashMap.put("poi_ugc_sub_score_opt_experiment", c1909360zg33);
        } else {
            Object obj3 = getDitoViewModel().z.get("poi_ugc_sub_score_opt_experiment");
            if (obj3 instanceof C1909360zg3) {
                c1909360zg3 = (C1909360zg3) obj3;
            } else {
                c1909360zg3 = null;
            }
            this.M = c1909360zg3;
        }
        if (!getDitoViewModel().z.contains("poi_ugc_rate_reply_experiment")) {
            C08XZ c08xz2 = new C08XZ();
            this.N = c08xz2;
            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("ugc_feeds");
            if (c1910320zhb != null) {
                DitoNode ditoNode = c1910320zhb.LIZ;
                if (ditoNode != null && (data2 = ditoNode.getData()) != null && (jsonObject2 = data2.LIZ) != null && (asJsonObject2 = jsonObject2.getAsJsonObject("ab_params")) != null && (jsonElement2 = asJsonObject2.get("life_rate_support_reply")) != null && (numValueOf2 = Integer.valueOf(jsonElement2.getAsInt())) != null) {
                    c08xz2.LIZIZ = numValueOf2.intValue();
                }
                DitoNode ditoNode2 = c1910320zhb.LIZ;
                if (ditoNode2 != null && (data = ditoNode2.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject = jsonObject.getAsJsonObject("ab_params")) != null && (jsonElement = asJsonObject.get("life_rate_product_detail_support_digg")) != null && (numValueOf = Integer.valueOf(jsonElement.getAsInt())) != null) {
                    c08xz2.LIZ = numValueOf.intValue();
                }
            }
            ConcurrentHashMap<String, Object> concurrentHashMap2 = getDitoViewModel().z;
            C08XZ c08xz3 = this.N;
            Intrinsics.checkNotNull(c08xz3);
            concurrentHashMap2.put("poi_ugc_rate_reply_experiment", c08xz3);
        } else {
            Object obj4 = getDitoViewModel().z.get("poi_ugc_rate_reply_experiment");
            if (obj4 instanceof C08XZ) {
                c08xz = (C08XZ) obj4;
            } else {
                c08xz = null;
            }
            this.N = c08xz;
        }
        View containerView = getContainerView();
        this.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.vk0);
        this.x = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.e5x);
        this.y = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.pbv);
        this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.l___res_0x7f0a52d6);
        this.A = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.yw8);
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.yw__res_0x7f0aa270);
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.yw9);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.yw_);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.f6a);
        this.F = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.v18);
        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.v19);
        this.H = (PoiUgcCellTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.t_n_res_0x7f0a8526);
        this.I = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.t_4_res_0x7f0a8537);
        addView(containerView);
        Object obj5 = getDitoViewModel().z.get("poi_detail");
        if (obj5 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj5;
        }
        this.L = poiDetail;
        getDitoViewModel().g.LJJJJLI().observe(this, new C1313004yD(new ALambdaS921S0100000_37(this, 402)));
        DitoFragment ditoFragment = getDitoViewModel().a;
        if (ditoFragment != null && (abstractInteractBehaviorDW = ditoFragment.dW()) != null) {
            ((ArrayList) abstractInteractBehaviorDW.h).add(new C1EBH() { // from class: X.0zgR
                @Override // X.C1EBH
                public final void LIZ() {
                }

                @Override // X.C1EBH
                public final void LIZIZ(int i) {
                    if (i > 0) {
                        this.LIZ.getDitoViewModel().z.put("has_user_scroll", Boolean.TRUE);
                    }
                }
            });
        }
        getDataCenter().LIZJ().observe(this, new C1313004yD(new ALambdaS921S0100000_37(this, 403)));
        getDataCenter().LJJJJZ(1, "ugc_nps_close").observe(this, new C1313004yD(new ALambdaS926S0100000_42(this, 346)));
        getDataCenter().LJJJJZ(1, "delete_local_delete_item").observe(this, new C1313004yD(new ALambdaS921S0100000_37(this, 404)));
        getDataCenter().LJJJJZ(1, "handle_space_divider").observe(this, new C1313004yD(new ALambdaS926S0100000_42(this, 347)));
        getDataCenter().LJJJJZ(1, "on_select_ugc_tag").observe(this, new C1313004yD(new ALambdaS921S0100000_37(this, 405)));
        getDataCenter().LJJJJZ(1, "reset_float_ugc_tag_state").observe(this, new C1313004yD(new ALambdaS921S0100000_37(this, 406)));
        EventBusWrapper.register(this);
        CopyOnWriteArrayList<C16FU> copyOnWriteArrayList = C16FK.LIZ;
        C16FA listener = this.R;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C16FK.LIZ.add(listener);
        PoiRepeatTextureBgView poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id._0fc_res_0x7f0aac3c);
        Intrinsics.checkNotNull(poiRepeatTextureBgView);
        PoiUgcUiHelperKt.LJ(containerView, poiRepeatTextureBgView, this.f11436O);
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0731  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJJJI():void");
    }

    public void setAweme(Aweme aweme) {
        this.U = aweme;
    }

    @Override // X.InterfaceC1917140zsb
    public void setHalfShown(boolean z) {
        this.S = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setRandomSelected(boolean z) {
        this.V = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setStatus(int i) {
        this.T = i;
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJII(int i) {
        PoiFeedVideoView poiFeedVideoView = (PoiFeedVideoView) LJJJJZI(R.id._4bi_res_0x7f0ac4e6);
        poiFeedVideoView.LJIIJ(poiFeedVideoView.a);
    }

    public final Integer LJJLJLI(PoiUgcFeedItem poiUgcFeedItem) {
        if (poiUgcFeedItem != null) {
            return poiUgcFeedItem.getOrderIndex();
        }
        return null;
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIII(int i) {
        PoiFeedVideoView poiFeedVideoView = (PoiFeedVideoView) LJJJJZI(R.id._4bi_res_0x7f0ac4e6);
        p shareInfo = poiFeedVideoView.getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIIIZZ("");
        }
        if (i != 0 && i != 1) {
            return;
        }
        poiFeedVideoView.LJIIJ(poiFeedVideoView.a);
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJJZZIII(boolean z) {
        DuxPopover duxPopover = this.W;
        if (duxPopover != null && duxPopover.isShowing()) {
            if (z) {
                DuxPopover duxPopover2 = this.W;
                if (duxPopover2 != null) {
                    duxPopover2.LJFF();
                }
            } else {
                DuxPopover duxPopover3 = this.W;
                if (duxPopover3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover3);
                }
            }
            View viewLJJJJZI = LJJJJZI(R.id.f59);
            if (viewLJJJJZI != null) {
                viewLJJJJZI.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi7", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcFlowFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJLIIIIJ(PoiUgcFeedItem poiUgcFeedItem) {
        String strLIZIZ;
        Long replyCntNum;
        Long replyCntNum2;
        C08XZ c08xz = this.N;
        if (c08xz != null && c08xz.LIZIZ == 1) {
            LinearLayout linearLayout = this.F;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.F;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(334)));
            }
            DmtTextView dmtTextView = this.G;
            if (dmtTextView != null) {
                ReplyGroup replyGroup = poiUgcFeedItem.getReplyGroup();
                long jLongValue = 0;
                if (replyGroup != null && (replyCntNum = replyGroup.getReplyCntNum()) != null && replyCntNum.longValue() > 0) {
                    ReplyGroup replyGroup2 = poiUgcFeedItem.getReplyGroup();
                    if (replyGroup2 != null && (replyCntNum2 = replyGroup2.getReplyCntNum()) != null) {
                        jLongValue = replyCntNum2.longValue();
                    }
                    strLIZIZ = C1HGI.LIZIZ(jLongValue);
                } else {
                    strLIZIZ = "";
                }
                dmtTextView.setText(strLIZIZ);
            }
            LinearLayout linearLayout3 = this.F;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS18S0200000_4(poiUgcFeedItem, this, 273));
                return;
            }
            return;
        }
        LinearLayout linearLayout4 = this.F;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
    }

    public final EventMapBuilder LJJLIIIJLJLI(PoiUgcReplyInfo poiUgcReplyInfo) {
        Long itemId;
        long jLongValue;
        String str;
        Long replyId;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        C1909120zff model = getModel();
        Integer numValueOf = null;
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            itemId = poiUgcFeedItemLIZJ.getItemId();
        } else {
            itemId = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate_id", String.valueOf(itemId));
        if (poiUgcReplyInfo != null && (replyId = poiUgcReplyInfo.getReplyId()) != null) {
            jLongValue = replyId.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("reply_id", jLongValue);
        if (poiUgcReplyInfo != null) {
            numValueOf = Integer.valueOf(poiUgcReplyInfo.getReplyType());
        }
        eventMapBuilderNewBuilder.appendParam("reply_type", numValueOf);
        PoiBundle poiBundle = this.K;
        if (poiBundle == null || (str = poiBundle.from) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str);
        return eventMapBuilderNewBuilder;
    }

    public final Drawable LJJLJ(int i) {
        C1IWM c1iwm;
        C2226408h9 c2226408h9;
        C1IWM c1iwm2;
        C1IWM c1iwm3;
        C1IWM c1iwm4;
        C2226408h9 c2226408h92 = this.f11436O;
        UrlModel urlModelLJ = null;
        if (c2226408h92 != null && (c1iwm = c2226408h92.LIZLLL) != null && c1iwm.LIZLLL() != null && (c2226408h9 = this.f11436O) != null && (c1iwm2 = c2226408h9.LIZLLL) != null && c1iwm2.LJ() != null) {
            SmartImageView smartImageView = new SmartImageView(getContext());
            if (C1914650zoa.LIZIZ()) {
                C2226408h9 c2226408h93 = this.f11436O;
                if (c2226408h93 != null && (c1iwm4 = c2226408h93.LIZLLL) != null) {
                    urlModelLJ = c1iwm4.LIZLLL();
                }
            } else {
                C2226408h9 c2226408h94 = this.f11436O;
                if (c2226408h94 != null && (c1iwm3 = c2226408h94.LIZLLL) != null) {
                    urlModelLJ = c1iwm3.LJ();
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJ));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            return smartImageView.getDrawable();
        }
        return ResourcesCompat.getDrawable(getContext().getResources(), i, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        JSONObject jSONObject;
        if (c895903Vi != null && (jSONObject = c895903Vi.LIZIZ) != null) {
            strOptString = jSONObject.optString("eventName");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "poi_recommend_collect")) {
            try {
                RateRecommendDish rateRecommendDish = (RateRecommendDish) LJJJJZI(R.id.vkz);
                if (rateRecommendDish != null) {
                    JSONObject params = c895903Vi.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(params, "params");
                    rateRecommendDish.LJJI(params);
                }
                JSONObject params2 = c895903Vi.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(params2, "params");
                LJLJLLL(params2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.u.poi7", "ojsbrocase", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) {
        String string;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        Long itemId;
        String string2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        Long itemId2;
        super.LJJJJL(i);
        if (!Intrinsics.areEqual(getDitoViewModel().z.get("has_user_scroll"), Boolean.TRUE)) {
            return;
        }
        Set<String> instantUniqueIdSet = getInstantUniqueIdSet();
        C1909120zff model = getModel();
        String str = "";
        if (model == null || (poiUgcFeedItemLIZJ3 = model.LIZJ()) == null || (itemId2 = poiUgcFeedItemLIZJ3.getItemId()) == null || (string = itemId2.toString()) == null) {
            string = "";
        }
        if (instantUniqueIdSet.contains(string)) {
            return;
        }
        Set<String> instantUniqueIdSet2 = getInstantUniqueIdSet();
        C1909120zff model2 = getModel();
        if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null && (itemId = poiUgcFeedItemLIZJ2.getItemId()) != null && (string2 = itemId.toString()) != null) {
            str = string2;
        }
        instantUniqueIdSet2.add(str);
        C1909120zff model3 = getModel();
        if (model3 != null) {
            poiUgcFeedItemLIZJ = model3.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_poi_comment_content_instant", mapBuilder);
    }

    public final void LJJJLZIJ(PoiUgcFeedItem poiUgcFeedItem) {
        if (poiUgcFeedItem.getCanDelete() && poiUgcFeedItem.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            LJJJJZI(R.id.d98).setVisibility(0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZJ = C12ZW.LIZJ(context, R.drawable.__res_0x7f084d17);
            PoiUgcFeedItem poiUgcFeedItemLIZJ = null;
            if (drawableLIZJ != null) {
                drawableLIZJ.setBounds(0, 0, DimensUtilKt.getDp(16), DimensUtilKt.getDp(16));
            } else {
                drawableLIZJ = null;
            }
            ((AppCompatTextView) LJJJJZI(R.id.d98)).setCompoundDrawables(drawableLIZJ, null, null, null);
            if (!poiUgcFeedItem.getHasMobDeleteShow()) {
                C1909120zff model = getModel();
                if (model != null) {
                    poiUgcFeedItemLIZJ = model.LIZJ();
                }
                Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_poi_comment_delete", mapBuilder);
                poiUgcFeedItem.setHasMobDeleteShow(true);
            }
            View viewLJJJJZI = LJJJJZI(R.id.d98);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJJZI, new ACListenerS6S0300000_4(viewLJJJJZI, this, poiUgcFeedItem, 63));
            return;
        }
        LJJJJZI(R.id.d98).setVisibility(8);
    }

    public final void LJJL(PoiUgcFeedItem poiUgcFeedItem) {
        boolean zLIZ;
        boolean z;
        int i;
        int dp;
        List<PoiUgcReplyInfo> replys;
        int i2;
        int i3;
        int i4;
        if (poiUgcFeedItem.getNeedHideDivider()) {
            LJJJJZI(R.id.line).setVisibility(4);
        } else {
            LJJJJZI(R.id.line).setVisibility(0);
        }
        View viewLJJJJZI = LJJJJZI(R.id.line);
        PoiBundle poiBundle = this.K;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            zLIZ = C1914620zoX.LIZ();
        } else {
            zLIZ = true;
        }
        C1909360zg3 c1909360zg3 = this.M;
        if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<PoiUgcReplyInfo> replys2 = poiUgcFeedItem.getReplys();
            if (replys2 != null && !replys2.isEmpty()) {
                i4 = 12;
            } else {
                i4 = 8;
            }
            dp = DimensUtilKt.getDp(i4);
        } else if (this.f11435J && ((replys = poiUgcFeedItem.getReplys()) == null || replys.isEmpty())) {
            if (zLIZ) {
                i2 = 12;
            } else {
                i2 = 14;
            }
            dp = DimensUtilKt.getDp(i2);
        } else {
            if (zLIZ) {
                i = 16;
            } else {
                i = 18;
            }
            dp = DimensUtilKt.getDp(i);
        }
        if (C1914650zoa.LIZ()) {
            dp -= DimensUtilKt.getDp(4);
        }
        ViewGroup.LayoutParams layoutParams = viewLJJJJZI.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = dp;
            C1909360zg3 c1909360zg32 = this.M;
            if (c1909360zg32 != null && c1909360zg32.LIZ()) {
                if (poiUgcFeedItem.getLastUgcRate()) {
                    i3 = 16;
                } else {
                    i3 = 54;
                }
                marginLayoutParams.leftMargin = DimensUtilKt.getDp(i3);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJLLL(org.json.JSONObject r17) throws org.json.JSONException {
        /*
            r16 = this;
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r16.getModel()
            if (r0 == 0) goto Ld4
            java.lang.Object r4 = r0.LIZJ()
            com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r4 = (com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem) r4
            if (r4 == 0) goto Ld4
            com.ss.android.ugc.aweme.poi.model.feed.ContentExtra r0 = r4.getContentExtra()
            if (r0 == 0) goto Ld4
            com.ss.android.ugc.aweme.poi.model.feed.RecFoodsDetailGroup r12 = r0.getRecFoodExtra()
            if (r12 == 0) goto Ld4
            java.lang.String r3 = r12.getRecFoodListData()
            r1 = 1
            if (r3 == 0) goto Ld3
            int r0 = r3.length()
            if (r0 == 0) goto Ld3
            java.lang.String r0 = "data"
            r2 = r17
            org.json.JSONObject r2 = r2.optJSONObject(r0)
            r15 = 0
            if (r2 == 0) goto L61
            java.lang.String r0 = "id"
            java.lang.String r13 = r2.optString(r0)
            java.lang.String r0 = "count"
            int r0 = r2.optInt(r0)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "status"
            int r10 = r2.optInt(r0)
            java.lang.String r0 = "rate_id"
            java.lang.String r2 = r2.optString(r0)
            if (r2 != 0) goto L52
        L50:
            java.lang.String r2 = ""
        L52:
            java.lang.Long r0 = r4.getItemId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L65
            return
        L61:
            r13 = r15
            r11 = r15
            r10 = 0
            goto L50
        L65:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>(r3)
            java.lang.String r8 = "items"
            org.json.JSONArray r7 = r9.optJSONArray(r8)
            if (r7 != 0) goto L77
            org.json.JSONArray r7 = new org.json.JSONArray
            r7.<init>()
        L77:
            int r6 = r7.length()
            r5 = 0
        L7c:
            if (r5 >= r6) goto Lc8
            org.json.JSONObject r4 = r7.optJSONObject(r5)
            if (r4 == 0) goto Lc6
            java.lang.String r0 = "lynx_update_data"
            org.json.JSONObject r3 = r4.optJSONObject(r0)
        L8a:
            java.lang.String r2 = "footer_update_data"
            if (r3 == 0) goto L94
            java.lang.String r0 = r3.optString(r2)
            if (r0 != 0) goto L96
        L94:
            java.lang.String r0 = "{}"
        L96:
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r0)
            java.lang.String r0 = "item_id"
            java.lang.String r0 = r14.optString(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)
            if (r0 == 0) goto Lc0
            java.lang.String r0 = "collect_count"
            r14.put(r0, r11)
            if (r10 != r1) goto Lc4
            r1 = 1
        Laf:
            java.lang.String r0 = "is_collected"
            r14.put(r0, r1)
            if (r3 == 0) goto Lbd
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r14)
            r3.put(r2, r0)
        Lbd:
            r7.put(r5, r4)
        Lc0:
            int r5 = r5 + 1
            r1 = 1
            goto L7c
        Lc4:
            r1 = 0
            goto Laf
        Lc6:
            r3 = r15
            goto L8a
        Lc8:
            r9.put(r8, r7)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9)
            r12.setRecFoodListData(r0)
            return
        Ld3:
            return
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJLJLLL(org.json.JSONObject):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateUgcItemEvent(C16FD ugcOperation) throws JSONException {
        Long itemId;
        DuxPopover duxPopover;
        DuxPopover duxPopover2;
        String str;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        Intrinsics.checkNotNullParameter(ugcOperation, "ugcOperation");
        int i = ugcOperation.LIZ;
        PoiUgcFeedItem poiUgcFeedItem = ugcOperation.LIZIZ;
        C1909120zff model = getModel();
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            itemId = poiUgcFeedItemLIZJ.getItemId();
        } else {
            itemId = null;
        }
        if (Intrinsics.areEqual(itemId, poiUgcFeedItem.getItemId())) {
            if (i == OperationType.DELETE.ordinal()) {
                LJJLIIIJLLLLLLLZ();
            } else if (i == OperationType.SET_ANONYMOUS.ordinal()) {
                LJLJI(poiUgcFeedItem);
            } else {
                OperationType operationType = OperationType.DIGG_RELATED;
                if (i == operationType.ordinal()) {
                    LJLJJL(poiUgcFeedItem, operationType);
                } else {
                    OperationType operationType2 = OperationType.BURY_RELATED;
                    if (i == operationType2.ordinal()) {
                        LJLJJL(poiUgcFeedItem, operationType2);
                    }
                }
            }
            if (i == OperationType.DIGG_RELATED.ordinal()) {
                str = "click_like_disappear";
            } else {
                str = "click_dislike_disappear";
            }
            String str2 = ugcOperation.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            LJLIIL(str, str2);
        }
        if (i == OperationType.DIGG_RELATED.ordinal() || i == OperationType.BURY_RELATED.ordinal()) {
            LJJZZIII(true);
            PoiUgcCommentMobHelper.LIZ = Boolean.FALSE;
        }
        if (i == OperationType.PAGE_CHANGE.ordinal() && (duxPopover = this.W) != null && duxPopover.isShowing() && (duxPopover2 = this.W) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
        }
    }

    public final void LJJLIIIJ(PoiUgcFeedItem poiUgcFeedItem) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C1909360zg3 c1909360zg3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        ViewGroup viewGroup;
        C1909360zg3 c1909360zg32 = this.M;
        if (c1909360zg32 != null && !c1909360zg32.LIZIZ()) {
            return;
        }
        List<RateTag> scoreTags = poiUgcFeedItem.getScoreTags();
        if (scoreTags != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scoreTags, 10));
            Iterator<T> it = scoreTags.iterator();
            while (it.hasNext()) {
                arrayList.add(((RateTag) it.next()).getCellMode());
            }
        } else {
            arrayList = null;
        }
        View viewLJJJJZI = LJJJJZI(R.id.wxi);
        if (viewLJJJJZI != null) {
            viewLJJJJZI.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) LJJJJZI(R.id.wxh);
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            List<RateTag> contentTags = poiUgcFeedItem.getContentTags();
            if (contentTags != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contentTags, 10));
                Iterator<T> it2 = contentTags.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((RateTag) it2.next()).getCellMode());
                }
            } else {
                arrayList2 = null;
            }
            C1909360zg3 c1909360zg33 = this.M;
            if ((c1909360zg33 != null && c1909360zg33.LIZJ()) || ((c1909360zg3 = this.M) != null && c1909360zg3.LIZ() && arrayList2 != null && (!arrayList2.isEmpty()))) {
                View viewLJJJJZI2 = LJJJJZI(R.id.wxi);
                if (viewLJJJJZI2 != null) {
                    viewLJJJJZI2.setVisibility(0);
                }
                C1909360zg3 c1909360zg34 = this.M;
                if (c1909360zg34 != null && c1909360zg34.LIZJ() && (viewGroup = (ViewGroup) LJJJJZI(R.id.wxh)) != null) {
                    DmtTextView dmtTextView = new DmtTextView(getContext());
                    dmtTextView.setTextSize(12.0f);
                    dmtTextView.setText(ResUtilKt.getString(R.string.__res_0x7f11699e));
                    dmtTextView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060247));
                    viewGroup.addView(dmtTextView);
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    RateCommonTag rateCommonTag = (RateCommonTag) it3.next();
                    if (rateCommonTag != null) {
                        if (rateCommonTag.getContentType() == RateCommonTagType.IMAGE.getValue()) {
                            ViewGroup viewGroup3 = (ViewGroup) LJJJJZI(R.id.wxh);
                            if (viewGroup3 != null) {
                                Context context = getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C1909120zff model = getModel();
                                if (model != null) {
                                    poiUgcFeedItemLIZJ = model.LIZJ();
                                } else {
                                    poiUgcFeedItemLIZJ = null;
                                }
                                Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                viewGroup3.addView(PoiUgcUiHelperKt.LIZ(context, rateCommonTag, mapBuilder));
                            }
                        } else {
                            ViewGroup viewGroup4 = (ViewGroup) LJJJJZI(R.id.wxh);
                            if (viewGroup4 != null) {
                                Context context2 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                C1909120zff model2 = getModel();
                                if (model2 != null) {
                                    poiUgcFeedItemLIZJ2 = model2.LIZJ();
                                } else {
                                    poiUgcFeedItemLIZJ2 = null;
                                }
                                Map<String, String> mapBuilder2 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ2).builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                                viewGroup4.addView(PoiUgcUiHelperKt.LIZJ(context2, rateCommonTag, mapBuilder2, false));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJILLIZJL(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJLIIIJILLIZJL(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(final com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r13) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJLIIIJJI(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem):void");
    }

    public final void LJLJI(PoiUgcFeedItem poiUgcFeedItem) {
        JsonObject asJsonObject;
        String str;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        UserInfo userInfo;
        PoiSimpleUserStruct basicInfo;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiSimpleUserStruct basicInfo2;
        UrlModel avatar;
        List<String> urlList;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        String nickName;
        String uri;
        PoiSimpleUserStruct basicInfo3;
        UrlModel avatar2;
        PoiSimpleUserStruct basicInfo4;
        DitoNode ditoNode2;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        try {
            C1909120zff model = getModel();
            if (model != null && (ditoNode2 = model.LIZIZ.LIZ) != null && (data2 = ditoNode2.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                jsonObject2.addProperty("is_anonymous", Boolean.valueOf(poiUgcFeedItem.isAnonymous()));
            }
            C1909120zff model2 = getModel();
            PoiUgcFeedItem poiUgcFeedItemLIZJ4 = null;
            if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject2 = jsonObject.getAsJsonObject("user_info")) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("user_basic_info")) != null) {
                UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
                if (userInfo2 != null && (basicInfo4 = userInfo2.getBasicInfo()) != null) {
                    nickName = basicInfo4.getNickName();
                } else {
                    nickName = null;
                }
                asJsonObject3.addProperty("nickname", nickName);
                asJsonObject = asJsonObject3.getAsJsonObject("avatar_thumb");
                if (asJsonObject != null) {
                    UserInfo userInfo3 = poiUgcFeedItem.getUserInfo();
                    if (userInfo3 != null && (basicInfo3 = userInfo3.getBasicInfo()) != null && (avatar2 = basicInfo3.getAvatar()) != null) {
                        uri = avatar2.getUri();
                    } else {
                        uri = null;
                    }
                    asJsonObject.addProperty("uri", uri);
                }
            } else {
                asJsonObject = null;
            }
            JsonArray jsonArray = new JsonArray();
            UserInfo userInfo4 = poiUgcFeedItem.getUserInfo();
            if (userInfo4 != null && (basicInfo2 = userInfo4.getBasicInfo()) != null && (avatar = basicInfo2.getAvatar()) != null && (urlList = avatar.getUrlList()) != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            jsonArray.add(str);
            if (asJsonObject != null) {
                asJsonObject.add("url_list", jsonArray);
            }
            C1909120zff model3 = getModel();
            if (model3 != null && (poiUgcFeedItemLIZJ3 = model3.LIZJ()) != null) {
                poiUgcFeedItemLIZJ3.setAnonymous(poiUgcFeedItem.isAnonymous());
            }
            C1909120zff model4 = getModel();
            if (model4 != null && (poiUgcFeedItemLIZJ2 = model4.LIZJ()) != null && (userInfo = poiUgcFeedItemLIZJ2.getUserInfo()) != null) {
                UserInfo userInfo5 = poiUgcFeedItem.getUserInfo();
                if (userInfo5 != null) {
                    basicInfo = userInfo5.getBasicInfo();
                } else {
                    basicInfo = null;
                }
                userInfo.setBasicInfo(basicInfo);
            }
            C1909120zff model5 = getModel();
            if (model5 != null && (poiUgcFeedItemLIZJ = model5.LIZJ()) != null) {
                C1909120zff model6 = getModel();
                if (model6 != null) {
                    poiUgcFeedItemLIZJ4 = model6.LIZJ();
                }
                Integer numLJJLJLI = LJJLJLI(poiUgcFeedItemLIZJ4);
                if (numLJJLJLI != null) {
                    numLJJLJLI.intValue();
                }
                LJJLIIIJILLIZJL(poiUgcFeedItemLIZJ);
                LJJLIIIJJI(poiUgcFeedItemLIZJ);
            }
            LJLJJI(poiUgcFeedItem);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi7", "uanosta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJLJJI(PoiUgcFeedItem poiUgcFeedItem) {
        Object rawData;
        Object rawData2;
        JsonObject asJsonObject;
        PoiSimpleUserStruct basicInfo;
        UrlModel avatar;
        List<String> urlList;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        String nickName;
        String uri;
        PoiSimpleUserStruct basicInfo2;
        UrlModel avatar2;
        PoiSimpleUserStruct basicInfo3;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        C1279410jI0 data3;
        JsonObject jsonObject3;
        C1279410jI0 data4;
        JsonObject jsonObject4;
        C1279410jI0 data5;
        JsonObject jsonObject5;
        try {
            for (C1910320zhb c1910320zhb : ((LinkedHashMap) getDitoViewModel().F).values()) {
                ArrayList arrayList = new ArrayList();
                AFLambdaS401S0000000_42 aFLambdaS401S0000000_42 = AFLambdaS401S0000000_42.get$arr$(81);
                c1910320zhb.getClass();
                C1910320zhb.LJI(arrayList, aFLambdaS401S0000000_42, c1910320zhb);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1910320zhb c1910320zhb2 = (C1910320zhb) it.next();
                    DitoNode ditoNode = c1910320zhb2.LIZ;
                    String str = null;
                    if (ditoNode != null) {
                        rawData = ditoNode.getRawData();
                    } else {
                        rawData = null;
                    }
                    if (rawData instanceof PoiUgcFeedItem) {
                        DitoNode ditoNode2 = c1910320zhb2.LIZ;
                        if (ditoNode2 != null) {
                            rawData2 = ditoNode2.getRawData();
                        } else {
                            rawData2 = null;
                        }
                        Intrinsics.checkNotNull(rawData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem");
                        if (Intrinsics.areEqual(((PoiUgcFeedItem) rawData2).getItemId(), poiUgcFeedItem.getItemId())) {
                            DitoNode ditoNode3 = c1910320zhb2.LIZ;
                            if (ditoNode3 != null && (data5 = ditoNode3.getData()) != null && (jsonObject5 = data5.LIZ) != null) {
                                jsonObject5.addProperty("has_content_digged_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentDiggedByRequestUser()));
                            }
                            DitoNode ditoNode4 = c1910320zhb2.LIZ;
                            if (ditoNode4 != null && (data4 = ditoNode4.getData()) != null && (jsonObject4 = data4.LIZ) != null) {
                                jsonObject4.addProperty("has_content_buried_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentBuriedByRequestUser()));
                            }
                            DitoNode ditoNode5 = c1910320zhb2.LIZ;
                            if (ditoNode5 != null && (data3 = ditoNode5.getData()) != null && (jsonObject3 = data3.LIZ) != null) {
                                jsonObject3.addProperty("digged_count", Integer.valueOf(poiUgcFeedItem.getDiggedCount()));
                            }
                            DitoNode ditoNode6 = c1910320zhb2.LIZ;
                            if (ditoNode6 != null && (data2 = ditoNode6.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                                jsonObject2.addProperty("is_anonymous", Boolean.valueOf(poiUgcFeedItem.isAnonymous()));
                            }
                            DitoNode ditoNode7 = c1910320zhb2.LIZ;
                            if (ditoNode7 != null && (data = ditoNode7.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject2 = jsonObject.getAsJsonObject("user_info")) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("user_basic_info")) != null) {
                                UserInfo userInfo = poiUgcFeedItem.getUserInfo();
                                if (userInfo != null && (basicInfo3 = userInfo.getBasicInfo()) != null) {
                                    nickName = basicInfo3.getNickName();
                                } else {
                                    nickName = null;
                                }
                                asJsonObject3.addProperty("nickname", nickName);
                                asJsonObject = asJsonObject3.getAsJsonObject("avatar_thumb");
                                if (asJsonObject != null) {
                                    UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
                                    if (userInfo2 != null && (basicInfo2 = userInfo2.getBasicInfo()) != null && (avatar2 = basicInfo2.getAvatar()) != null) {
                                        uri = avatar2.getUri();
                                    } else {
                                        uri = null;
                                    }
                                    asJsonObject.addProperty("uri", uri);
                                }
                            } else {
                                asJsonObject = null;
                            }
                            JsonArray jsonArray = new JsonArray();
                            UserInfo userInfo3 = poiUgcFeedItem.getUserInfo();
                            if (userInfo3 != null && (basicInfo = userInfo3.getBasicInfo()) != null && (avatar = basicInfo.getAvatar()) != null && (urlList = avatar.getUrlList()) != null) {
                                str = urlList.get(0);
                            }
                            jsonArray.add(str);
                            if (asJsonObject != null) {
                                asJsonObject.add("url_list", jsonArray);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi7", "ucarat", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJJLL(PoiUgcFeedItem poiUgcFeedItem) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        boolean z3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        int dp;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        List<RateTag> contentTags = poiUgcFeedItem.getContentTags();
        PoiUgcFeedItem poiUgcFeedItemLIZJ6 = null;
        if (contentTags != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contentTags, 10));
            Iterator<T> it = contentTags.iterator();
            while (it.hasNext()) {
                arrayList.add(((RateTag) it.next()).getCellMode());
            }
        } else {
            arrayList = null;
        }
        HorizontalScrollView horizontalScrollView = this.x;
        if (horizontalScrollView != null) {
            horizontalScrollView.setVisibility(8);
        }
        PoiUgcCellTagView poiUgcCellTagView = this.H;
        if (poiUgcCellTagView != null) {
            poiUgcCellTagView.setVisibility(8);
        }
        LinearLayout linearLayout = this.y;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            HorizontalScrollView horizontalScrollView2 = this.x;
            if (horizontalScrollView2 != null) {
                horizontalScrollView2.setVisibility(0);
            }
            PoiUgcCellTagView poiUgcCellTagView2 = this.H;
            if (poiUgcCellTagView2 != null) {
                poiUgcCellTagView2.setVisibility(0);
                List<RateTag> contentTags2 = poiUgcFeedItem.getContentTags();
                C1909120zff model = getModel();
                if (model != null) {
                    poiUgcFeedItemLIZJ5 = model.LIZJ();
                } else {
                    poiUgcFeedItemLIZJ5 = null;
                }
                Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ5).builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                poiUgcCellTagView2.LIZLLL(contentTags2, mapBuilder, false);
            }
            LinearLayout linearLayout2 = this.y;
            if (linearLayout2 != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    RateCommonTag rateCommonTag = (RateCommonTag) it2.next();
                    if (rateCommonTag != null) {
                        if (rateCommonTag.getContentType() == RateCommonTagType.IMAGE.getValue()) {
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C1909120zff model2 = getModel();
                            if (model2 != null) {
                                poiUgcFeedItemLIZJ3 = model2.LIZJ();
                            } else {
                                poiUgcFeedItemLIZJ3 = null;
                            }
                            Map<String, String> mapBuilder2 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ3).builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                            linearLayout2.addView(PoiUgcUiHelperKt.LIZ(context, rateCommonTag, mapBuilder2));
                        } else {
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            C1909120zff model3 = getModel();
                            if (model3 != null) {
                                poiUgcFeedItemLIZJ4 = model3.LIZJ();
                            } else {
                                poiUgcFeedItemLIZJ4 = null;
                            }
                            Map<String, String> mapBuilder3 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ4).builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
                            linearLayout2.addView(PoiUgcUiHelperKt.LIZJ(context2, rateCommonTag, mapBuilder3, false));
                        }
                    }
                }
            }
        }
        C1909360zg3 c1909360zg3 = this.M;
        if (c1909360zg3 != null && c1909360zg3.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (arrayList != null && !arrayList.isEmpty()) {
                dp = 0;
            } else {
                dp = DimensUtilKt.getDp(8);
            }
            LinearLayout linearLayout3 = this.z;
            if (linearLayout3 != null) {
                ViewExtensionFunctionsKt.setMargin(linearLayout3, DimensUtilKt.getDp(5), ((int) (DimensUtilKt.getDp(10) * 0.88235295f)) + dp, DimensUtilKt.getDp(16), 0);
            }
        }
        C1909360zg3 c1909360zg32 = this.M;
        if (c1909360zg32 != null && c1909360zg32.LIZ()) {
            LinearLayout linearLayout4 = this.z;
            if (linearLayout4 != null) {
                ViewExtensionFunctionsKt.setMargin(linearLayout4, DimensUtilKt.getDp(5), (int) (DimensUtilKt.getDp(10) * 0.88235295f), DimensUtilKt.getDp(16), 0);
            }
            List<RateTag> scoreTags = poiUgcFeedItem.getScoreTags();
            if (scoreTags != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scoreTags, 10));
                Iterator<T> it3 = scoreTags.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((RateTag) it3.next()).getCellMode());
                }
            } else {
                arrayList2 = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && arrayList2 != null && !arrayList2.isEmpty()) {
                HorizontalScrollView horizontalScrollView3 = this.x;
                if (horizontalScrollView3 != null) {
                    horizontalScrollView3.setVisibility(0);
                }
                LinearLayout linearLayout5 = this.y;
                if (linearLayout5 != null) {
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        RateCommonTag rateCommonTag2 = (RateCommonTag) it4.next();
                        if (rateCommonTag2 != null) {
                            if (rateCommonTag2.getContentType() == RateCommonTagType.IMAGE.getValue()) {
                                Context context3 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                C1909120zff model4 = getModel();
                                if (model4 != null) {
                                    poiUgcFeedItemLIZJ = model4.LIZJ();
                                } else {
                                    poiUgcFeedItemLIZJ = null;
                                }
                                Map<String, String> mapBuilder4 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder4, "builder(...)");
                                linearLayout5.addView(PoiUgcUiHelperKt.LIZ(context3, rateCommonTag2, mapBuilder4));
                            } else {
                                Context context4 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                C1909120zff model5 = getModel();
                                if (model5 != null) {
                                    poiUgcFeedItemLIZJ2 = model5.LIZJ();
                                } else {
                                    poiUgcFeedItemLIZJ2 = null;
                                }
                                Map<String, String> mapBuilder5 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ2).builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder5, "builder(...)");
                                linearLayout5.addView(PoiUgcUiHelperKt.LIZJ(context4, rateCommonTag2, mapBuilder5, false));
                            }
                        }
                    }
                }
                HorizontalScrollView horizontalScrollView4 = this.x;
                if (horizontalScrollView4 != null) {
                    ViewExtensionFunctionsKt.setMargin(horizontalScrollView4, 0, DimensUtilKt.getDp(6), 0, 0);
                }
                PoiUgcCellTagView poiUgcCellTagView3 = this.H;
                if (poiUgcCellTagView3 != null) {
                    poiUgcCellTagView3.setVisibility(0);
                    List<RateTag> scoreTags2 = poiUgcFeedItem.getScoreTags();
                    C1909120zff model6 = getModel();
                    if (model6 != null) {
                        poiUgcFeedItemLIZJ6 = model6.LIZJ();
                    }
                    Map<String, String> mapBuilder6 = LJJLIIIJJIZ(poiUgcFeedItemLIZJ6).builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder6, "builder(...)");
                    poiUgcCellTagView3.LIZLLL(scoreTags2, mapBuilder6, false);
                    ViewExtensionFunctionsKt.setMargin(poiUgcCellTagView3, 0, DimensUtilKt.getDp(6), DimensUtilKt.getDp(30), 0);
                    return;
                }
                return;
            }
            HorizontalScrollView horizontalScrollView5 = this.x;
            if (horizontalScrollView5 != null) {
                ViewExtensionFunctionsKt.setMargin(horizontalScrollView5, 0, 0, 0, 0);
            }
            PoiUgcCellTagView poiUgcCellTagView4 = this.H;
            if (poiUgcCellTagView4 != null) {
                ViewExtensionFunctionsKt.setMargin(poiUgcCellTagView4, 0, 0, DimensUtilKt.getDp(30), 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJLI(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem):void");
    }

    public final EventMapBuilder LJJLIIIJJIZ(PoiUgcFeedItem poiUgcFeedItem) {
        int iIntValue;
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        String uid;
        String aid;
        Long itemId;
        boolean z;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String avatarFrameId;
        String activityId;
        String id;
        boolean z2;
        String str12;
        int size;
        HashMap<String, String> map;
        HashMap map2;
        String mobParams;
        HashMap<String, String> map3;
        PoiUgcSearchOption poiUgcSearchOption;
        String str13;
        int length;
        String str14;
        ContentExtra contentExtra;
        RecFoodsDetailGroup recFoodExtra;
        List<RecFood> recFoods;
        int size2;
        CharSequence text;
        Layout layout;
        RecFoodsDetailGroup recommendDishs;
        List<RecFood> recFoods2;
        RecFoodsDetailGroup recommendDishs2;
        List<RecFood> recFoods3;
        HighQualityTag highQualityTag;
        UserInfo userInfo;
        PoiSimpleUserStruct basicInfo;
        PoiAvatarFrameStruct avatarFrame;
        UserInfo userInfo2;
        PoiSimpleUserStruct basicInfo2;
        PoiAvatarFrameStruct avatarFrame2;
        UserInfo userInfo3;
        PoiSimpleUserStruct basicInfo3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        List<Staffs> staffs;
        Staffs staffs2;
        SameUserRate sameUserRate;
        ContentParams contentParams;
        Aweme awemeInfo;
        UserInfo userInfo4;
        PoiSimpleUserStruct basicInfo4;
        int iIntValue2;
        int iIntValue3;
        int size3 = 0;
        if (this.Q != null) {
            Integer numLJJLJLI = LJJLJLI(poiUgcFeedItem);
            if (numLJJLJLI != null) {
                iIntValue2 = numLJJLJLI.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer num = this.Q;
            Intrinsics.checkNotNull(num);
            if (iIntValue2 < num.intValue()) {
                Integer numLJJLJLI2 = LJJLJLI(poiUgcFeedItem);
                if (numLJJLJLI2 != null) {
                    iIntValue3 = numLJJLJLI2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                numValueOf = Integer.valueOf(iIntValue3 + 1);
            } else {
                numValueOf = LJJLJLI(poiUgcFeedItem);
            }
        } else {
            Integer numLJJLJLI3 = LJJLJLI(poiUgcFeedItem);
            if (numLJJLJLI3 != null) {
                iIntValue = numLJJLJLI3.intValue();
            } else {
                iIntValue = 0;
            }
            numValueOf = Integer.valueOf(iIntValue + 1);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.K;
        String jSONString = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        PoiBundle poiBundle2 = this.K;
        if (poiBundle2 != null) {
            str2 = poiBundle2.from;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str2);
        PoiBundle poiBundle3 = this.K;
        if (poiBundle3 != null) {
            str3 = poiBundle3.awemeid;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
        if (poiUgcFeedItem != null && (userInfo4 = poiUgcFeedItem.getUserInfo()) != null && (basicInfo4 = userInfo4.getBasicInfo()) != null) {
            uid = basicInfo4.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate_author_id", uid);
        if (poiUgcFeedItem != null && (awemeInfo = poiUgcFeedItem.getAwemeInfo()) != null) {
            aid = awemeInfo.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (poiUgcFeedItem != null) {
            itemId = poiUgcFeedItem.getItemId();
        } else {
            itemId = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate_id", String.valueOf(itemId));
        if (poiUgcFeedItem != null && poiUgcFeedItem.isAnonymous()) {
            z = true;
        } else {
            z = false;
        }
        String str15 = "0";
        if (z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_public", str4);
        if (poiUgcFeedItem == null || !poiUgcFeedItem.getCanDelete()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_self_comment", str5);
        if (poiUgcFeedItem == null || !poiUgcFeedItem.getCanDelete()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_self_comment", str6);
        if (poiUgcFeedItem == null || (contentParams = poiUgcFeedItem.getContentParams()) == null || !Intrinsics.areEqual(contentParams.isLongComment(), Boolean.TRUE)) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_more_text_show", str7);
        if (poiUgcFeedItem == null || (sameUserRate = poiUgcFeedItem.getSameUserRate()) == null || !sameUserRate.isSameUserRate()) {
            str8 = "0";
        } else {
            str8 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_same_people_hide_comment", str8);
        if (LJJLJLI(poiUgcFeedItem) != null) {
            eventMapBuilderNewBuilder.appendParam("order", numValueOf);
        }
        eventMapBuilderNewBuilder.appendParam("has_craftsman", "0");
        String str16 = "";
        if (poiUgcFeedItem != null && (staffs = poiUgcFeedItem.getStaffs()) != null && (staffs2 = (Staffs) CollectionsKt___CollectionsKt.firstOrNull((List) staffs)) != null) {
            eventMapBuilderNewBuilder.appendParam("has_craftsman", ProfileManager.VERSION);
            String id2 = staffs2.getId();
            if (id2 == null) {
                id2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("craftsman_id", id2);
        }
        PoiBundle poiBundle4 = this.K;
        if (poiBundle4 != null && (map5 = poiBundle4.ugcMobParams) != null) {
            str9 = map5.get("personal_enter_page");
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("personal_enter_page", str9);
        PoiBundle poiBundle5 = this.K;
        if (poiBundle5 == null || (map4 = poiBundle5.ugcMobParams) == null || (str10 = map4.get("personal_enter_method")) == null) {
            str10 = "";
        }
        eventMapBuilderNewBuilder.appendParam("personal_enter_method", str10);
        if (poiUgcFeedItem == null || (userInfo3 = poiUgcFeedItem.getUserInfo()) == null || (basicInfo3 = userInfo3.getBasicInfo()) == null || basicInfo3.getAvatarFrame() == null) {
            str11 = "0";
        } else {
            str11 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_head_pendant_exist", str11);
        if (poiUgcFeedItem == null || (userInfo2 = poiUgcFeedItem.getUserInfo()) == null || (basicInfo2 = userInfo2.getBasicInfo()) == null || (avatarFrame2 = basicInfo2.getAvatarFrame()) == null || (avatarFrameId = avatarFrame2.getAvatarFrameId()) == null) {
            avatarFrameId = "";
        }
        eventMapBuilderNewBuilder.appendParam("pendant_id", avatarFrameId);
        if (poiUgcFeedItem == null || (userInfo = poiUgcFeedItem.getUserInfo()) == null || (basicInfo = userInfo.getBasicInfo()) == null || (avatarFrame = basicInfo.getAvatarFrame()) == null || (activityId = avatarFrame.getActivityId()) == null) {
            activityId = "";
        }
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        if (poiUgcFeedItem != null && (highQualityTag = poiUgcFeedItem.getHighQualityTag()) != null) {
            id = highQualityTag.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("high_quality_mark_type", id);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (poiUgcFeedItem != null && (recommendDishs2 = poiUgcFeedItem.getRecommendDishs()) != null && (recFoods3 = recommendDishs2.getRecFoods()) != null && (!recFoods3.isEmpty())) {
            z2 = true;
            str12 = ProfileManager.VERSION;
        } else {
            z2 = false;
            str12 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_recommend_dish", str12);
        if (z2) {
            if (poiUgcFeedItem != null && (recommendDishs = poiUgcFeedItem.getRecommendDishs()) != null && (recFoods2 = recommendDishs.getRecFoods()) != null) {
                size2 = recFoods2.size();
            } else {
                size2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("dish_cnt", size2);
            TextView textView = (TextView) LJJJJZI(R.id.vkz);
            if (textView == null || (layout = textView.getLayout()) == null || (text = layout.getText()) == null) {
                text = "";
            }
            int i = 0;
            for (int i2 = 0; i2 < text.length(); i2++) {
                if (text.charAt(i2) == 183) {
                    i++;
                }
            }
            eventMapBuilderNewBuilder.appendParam("show_dish_cnt", i + 1);
        }
        if (poiUgcFeedItem != null && (contentExtra = poiUgcFeedItem.getContentExtra()) != null && (recFoodExtra = contentExtra.getRecFoodExtra()) != null && (recFoods = recFoodExtra.getRecFoods()) != null) {
            size = recFoods.size();
        } else {
            size = 0;
        }
        eventMapBuilderNewBuilder.appendParam("subtitle_dish_cnt", size);
        if (poiUgcFeedItem != null && poiUgcFeedItem.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            Object obj = getDitoViewModel().z.get("current_search_option");
            if (!(obj instanceof PoiUgcSearchOption) || (poiUgcSearchOption = (PoiUgcSearchOption) obj) == null) {
                poiUgcSearchOption = new PoiUgcSearchOption(0, 0, 0, 0L);
            }
            List<UrlModel> images = poiUgcFeedItem.getImages();
            if (images == null || images.isEmpty()) {
                str13 = "0";
            } else {
                str13 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("has_pic", str13);
            String content = poiUgcFeedItem.getContent();
            if (content != null && content.length() != 0) {
                str15 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("has_text", str15);
            eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
            String content2 = poiUgcFeedItem.getContent();
            if (content2 != null) {
                length = content2.length();
            } else {
                length = 0;
            }
            eventMapBuilderNewBuilder.appendParam("text_length", length);
            List<UrlModel> images2 = poiUgcFeedItem.getImages();
            if (images2 != null) {
                size3 = images2.size();
            }
            eventMapBuilderNewBuilder.appendParam("pic_cnt", size3);
            eventMapBuilderNewBuilder.appendParam("if_valid_comment", PoiUgcCommentMobHelper.LIZIZ(poiUgcFeedItem));
            if (poiUgcFeedItem.getHasContentDiggedByRequestUser()) {
                str14 = "already_like";
            } else if (poiUgcFeedItem.getHasContentBuriedByRequestUser()) {
                str14 = "already_dislike";
            } else {
                str14 = "no_like_or_dislike";
            }
            eventMapBuilderNewBuilder.appendParam("comment_like_status", str14);
            eventMapBuilderNewBuilder.appendParam("if_dislike_exist", 1);
            eventMapBuilderNewBuilder.appendParam("tag_name", PoiUgcCommentMobHelper.LIZLLL(getDitoViewModel(), poiUgcSearchOption));
        }
        PoiBundle poiBundle6 = this.K;
        if (poiBundle6 != null) {
            map = poiBundle6.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        PoiBundle poiBundle7 = this.K;
        if (poiBundle7 != null && (map3 = poiBundle7.ugcMobParams) != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map3);
        }
        eventMapBuilderNewBuilder.appendParam("ugc_mob_params", jSONString);
        try {
            if (poiUgcFeedItem != null && (mobParams = poiUgcFeedItem.getMobParams()) != null) {
                str16 = mobParams;
            }
            Map<String, Object> map6 = JsonExtKt.toMap(new JSONObject(str16));
            if (!(map6 instanceof HashMap) || (map2 = (HashMap) map6) == null) {
                map2 = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi7", "bucom1ep", "java/lang/Exception", ProfileManager.VERSION);
            map2 = new HashMap();
        }
        for (Map.Entry entry : map2.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        return eventMapBuilderNewBuilder;
    }

    public final JsonObject LJJZZI(PoiUgcFeedItem poiUgcFeedItem, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        HashMap<String, String> map;
        String str9;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        HashMap<String, String> map7;
        JsonObject jsonObject = new JsonObject();
        PoiBundle poiBundle = this.K;
        String str10 = "";
        if (poiBundle == null || (str = poiBundle.enterId) == null) {
            str = "";
        }
        jsonObject.addProperty("poi_enter_id", str);
        PoiBundle poiBundle2 = this.K;
        if (poiBundle2 == null || (map7 = poiBundle2.ugcMobParams) == null || (str2 = map7.get("enter_from")) == null) {
            str2 = "";
        }
        jsonObject.addProperty("enter_from", str2);
        jsonObject.addProperty("enter_method", "click_subtitle_dish");
        PoiBundle poiBundle3 = this.K;
        if (poiBundle3 == null || (map6 = poiBundle3.ugcMobParams) == null || (str3 = map6.get("page_name")) == null) {
            str3 = "";
        }
        jsonObject.addProperty("page_name", str3);
        PoiBundle poiBundle4 = this.K;
        if (poiBundle4 == null || (str4 = poiBundle4.poiId) == null) {
            str4 = "";
        }
        jsonObject.addProperty("poi_id", str4);
        PoiBundle poiBundle5 = this.K;
        if (poiBundle5 == null || (map5 = poiBundle5.ugcMobParams) == null || (str5 = map5.get("poi_backend_type")) == null) {
            str5 = "";
        }
        jsonObject.addProperty("poi_backend_type", str5);
        PoiBundle poiBundle6 = this.K;
        if (poiBundle6 == null || (map4 = poiBundle6.ugcMobParams) == null || (str6 = map4.get("poi_device_samecity")) == null) {
            str6 = "";
        }
        jsonObject.addProperty("poi_device_samecity", str6);
        PoiBundle poiBundle7 = this.K;
        if (poiBundle7 == null || (map3 = poiBundle7.ugcMobParams) == null || (str7 = map3.get("poi_enter_page")) == null) {
            str7 = "";
        }
        jsonObject.addProperty("poi_enter_page", str7);
        PoiBundle poiBundle8 = this.K;
        if (poiBundle8 == null || (map2 = poiBundle8.ugcMobParams) == null || (str8 = map2.get("poi_enter_method")) == null) {
            str8 = "";
        }
        jsonObject.addProperty("poi_enter_method", str8);
        jsonObject.addProperty("tab_name", "comment_dish");
        jsonObject.addProperty("content_rank_index", Integer.valueOf(i));
        jsonObject.addProperty("rate_id", String.valueOf(poiUgcFeedItem.getItemId()));
        PoiBundle poiBundle9 = this.K;
        if (poiBundle9 != null && (map = poiBundle9.ugcMobParams) != null && (str9 = map.get("enter_from")) != null) {
            str10 = str9;
        }
        jsonObject.addProperty("previous_enter_from", str10);
        return jsonObject;
    }

    public final void LJLIIL(String str, String str2) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        Long itemId;
        String str3;
        String uid;
        int iIntValue;
        PoiSimpleUserStruct basicInfo;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        if (PoiUgcCommentMobHelper.LIZLLL) {
            return;
        }
        C1909120zff model = getModel();
        PoiUgcFeedItem poiUgcFeedItemLIZJ3 = null;
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        EventMapBuilder eventMapBuilderLJJLIIIJJIZ = LJJLIIIJJIZ(poiUgcFeedItemLIZJ);
        eventMapBuilderLJJLIIIJJIZ.appendParam("disappear_type", str);
        PoiUgcFeedItem poiUgcFeedItem = PoiUgcCommentMobHelper.LIZIZ;
        if (poiUgcFeedItem != null) {
            C1909120zff model2 = getModel();
            if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null) {
                itemId = poiUgcFeedItemLIZJ2.getItemId();
            } else {
                itemId = null;
            }
            if (Intrinsics.areEqual(itemId, poiUgcFeedItem.getItemId())) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            eventMapBuilderLJJLIIIJJIZ.appendParam("is_hint_rate", str3);
            eventMapBuilderLJJLIIIJJIZ.appendParam("hint_rate_id", String.valueOf(poiUgcFeedItem.getItemId()));
            UserInfo userInfo = poiUgcFeedItem.getUserInfo();
            String str4 = "";
            if (userInfo == null || (basicInfo = userInfo.getBasicInfo()) == null || (uid = basicInfo.getUid()) == null) {
                uid = "";
            }
            eventMapBuilderLJJLIIIJJIZ.appendParam("hint_rate_author_id", uid);
            C1909120zff model3 = getModel();
            if (model3 != null) {
                poiUgcFeedItemLIZJ3 = model3.LIZJ();
            }
            Integer numLJJLJLI = LJJLJLI(poiUgcFeedItemLIZJ3);
            if (numLJJLJLI != null) {
                iIntValue = numLJJLJLI.intValue();
            } else {
                iIntValue = 0;
            }
            eventMapBuilderLJJLIIIJJIZ.appendParam("hint_rate_order", String.valueOf(iIntValue + 1));
            if (C041T.LIZ(str2)) {
                eventMapBuilderLJJLIIIJJIZ.appendParam("comment_pic_status", str2);
            }
            if (C041T.LIZ(PoiUgcCommentMobHelper.LIZJ)) {
                String str5 = PoiUgcCommentMobHelper.LIZJ;
                if (str5 != null) {
                    str4 = str5;
                }
                eventMapBuilderLJJLIIIJJIZ.appendParam("hint_comment_status", str4);
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderLJJLIIIJJIZ.builder();
        Intrinsics.checkNotNull(mapBuilder);
        C1002310c54.LIZJ("close_poi_comment_click_hint", mapBuilder);
        PoiUgcCommentMobHelper.LIZLLL = true;
    }

    public final void LJJLL(Context context, PoiUgcFeedItem poiUgcFeedItem) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        HashMap<String, String> map;
        String str7;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        String redirectUrl;
        String str8 = null;
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS926S0100000_42(this, 345));
        C1909120zff model = getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        Map<String, String> mapBuilder = LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1015880cQxLIZIZ.LIZJ("click_poi_comment_author_head", mapBuilder);
        UserInfo userInfo = poiUgcFeedItem.getUserInfo();
        boolean z = false;
        if (userInfo != null && (redirectUrl = userInfo.getRedirectUrl()) != null && !StringsKt__StringsKt.contains$default((CharSequence) redirectUrl, (CharSequence) "poi_lynx_comment_center", false, 2, (Object) null)) {
            z = true;
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
            PoiBundle poiBundle = this.K;
            if (poiBundle != null) {
                str8 = poiBundle.enterId;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str8);
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C1002310c54.LIZJ("enter_personal_detail", mapBuilder2);
        }
        if (poiUgcFeedItem.isAnonymous()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f116aee).show();
            return;
        }
        UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
        if (userInfo2 == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(userInfo2.getRedirectUrl()).buildUpon();
        PoiBundle poiBundle2 = this.K;
        String str9 = "";
        if (poiBundle2 == null || (str = poiBundle2.enterId) == null) {
            str = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("poi_enter_id", str);
        PoiBundle poiBundle3 = this.K;
        if (poiBundle3 == null || (map6 = poiBundle3.ugcMobParams) == null || (str2 = map6.get("poi_enter_page")) == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("poi_enter_page", str2);
        PoiBundle poiBundle4 = this.K;
        if (poiBundle4 == null || (map5 = poiBundle4.ugcMobParams) == null || (str3 = map5.get("enter_from_merge")) == null) {
            str3 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enter_from_merge", str3);
        PoiBundle poiBundle5 = this.K;
        if (poiBundle5 == null || (map4 = poiBundle5.ugcMobParams) == null || (str4 = map4.get("personal_enter_page")) == null) {
            str4 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("personal_enter_page", str4);
        PoiBundle poiBundle6 = this.K;
        if (poiBundle6 == null || (map3 = poiBundle6.ugcMobParams) == null || (str5 = map3.get("poi_enter_method")) == null) {
            str5 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("poi_enter_method", str5);
        PoiBundle poiBundle7 = this.K;
        if (poiBundle7 == null || (map2 = poiBundle7.ugcMobParams) == null || (str6 = map2.get("personal_enter_method")) == null) {
            str6 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("personal_enter_method", str6);
        PoiBundle poiBundle8 = this.K;
        if (poiBundle8 != null && (map = poiBundle8.ugcMobParams) != null && (str7 = map.get("enter_from")) != null) {
            str9 = str7;
        }
        builderAppendQueryParameter6.appendQueryParameter("enter_from", str9);
        SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
    }

    public final void LJLJJL(PoiUgcFeedItem poiUgcFeedItem, OperationType operationType) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        int iIntValue;
        PoiUgcRateDecorateView poiUgcRateDecorateView;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        DitoNode ditoNode2;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        DitoNode ditoNode3;
        C1279410jI0 data3;
        JsonObject jsonObject3;
        try {
            C1909120zff model = getModel();
            if (model != null && (ditoNode3 = model.LIZIZ.LIZ) != null && (data3 = ditoNode3.getData()) != null && (jsonObject3 = data3.LIZ) != null) {
                jsonObject3.addProperty("has_content_digged_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentDiggedByRequestUser()));
            }
            C1909120zff model2 = getModel();
            if (model2 != null && (ditoNode2 = model2.LIZIZ.LIZ) != null && (data2 = ditoNode2.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                jsonObject2.addProperty("has_content_buried_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentBuriedByRequestUser()));
            }
            C1909120zff model3 = getModel();
            if (model3 != null && (ditoNode = model3.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null) {
                jsonObject.addProperty("digged_count", Integer.valueOf(poiUgcFeedItem.getDiggedCount()));
            }
            C1909120zff model4 = getModel();
            if (model4 != null && (poiUgcFeedItemLIZJ5 = model4.LIZJ()) != null) {
                poiUgcFeedItemLIZJ5.setHasContentDiggedByRequestUser(poiUgcFeedItem.getHasContentDiggedByRequestUser());
            }
            C1909120zff model5 = getModel();
            if (model5 != null && (poiUgcFeedItemLIZJ4 = model5.LIZJ()) != null) {
                poiUgcFeedItemLIZJ4.setHasContentBuriedByRequestUser(poiUgcFeedItem.getHasContentBuriedByRequestUser());
            }
            C1909120zff model6 = getModel();
            if (model6 != null && (poiUgcFeedItemLIZJ3 = model6.LIZJ()) != null) {
                poiUgcFeedItemLIZJ3.setDiggedCount(poiUgcFeedItem.getDiggedCount());
            }
            C1909120zff model7 = getModel();
            if (model7 != null && (poiUgcFeedItemLIZJ = model7.LIZJ()) != null) {
                C1909120zff model8 = getModel();
                if (model8 != null) {
                    poiUgcFeedItemLIZJ2 = model8.LIZJ();
                } else {
                    poiUgcFeedItemLIZJ2 = null;
                }
                Integer numLJJLJLI = LJJLJLI(poiUgcFeedItemLIZJ2);
                if (numLJJLJLI != null) {
                    iIntValue = numLJJLJLI.intValue();
                } else {
                    iIntValue = 0;
                }
                LJJJZ(poiUgcFeedItemLIZJ, iIntValue, operationType);
                RatePhotosView ratePhotosView = (RatePhotosView) LJJJJZI(R.id.s_u_res_0x7f0a7f17);
                if (ratePhotosView != null && (poiUgcRateDecorateView = ratePhotosView.f11758m) != null) {
                    poiUgcRateDecorateView.H1(operationType);
                }
            }
            LJLJJI(poiUgcFeedItem);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi7", "udigca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.16FA] */
    public PoiUgcFlowFeedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.f11435J = !C1914650zoa.LIZ();
        this.P = new ALambdaS873S0100000_42(this, 416);
        this.R = new C16FW() { // from class: X.16FA
            @Override // X.C16FU
            public final void LIZIZ(C16FJ params) throws JSONException {
                Long itemId;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model = this.LIZ.getModel();
                if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId))) {
                    PoiUgcFlowFeedView poiUgcFlowFeedView = this.LIZ;
                    poiUgcFlowFeedView.getDitoViewModel().z.put("remove_rate", Boolean.TRUE);
                    poiUgcFlowFeedView.LJJLIIIJLLLLLLLZ();
                }
            }

            @Override // X.C16FU
            public final void LIZ(C16FJ params) {
                Long itemId;
                PoiUgcFlowFeedView poiUgcFlowFeedView;
                C1909120zff model;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                UserInfo userInfo;
                PoiSimpleUserStruct basicInfo;
                String uri;
                PoiUgcFeedItem poiUgcFeedItemLIZJ2;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model2 = this.LIZ.getModel();
                List<String> urlList = null;
                if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ2.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId)) && (model = (poiUgcFlowFeedView = this.LIZ).getModel()) != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    PoiSimpleUserStruct poiSimpleUserStruct = params.LJIIIZ;
                    if (poiSimpleUserStruct != null && (userInfo = poiUgcFeedItemLIZJ.getUserInfo()) != null && (basicInfo = userInfo.getBasicInfo()) != null) {
                        basicInfo.setNickName(poiSimpleUserStruct.getNickName());
                        UrlModel avatar = basicInfo.getAvatar();
                        if (avatar != null) {
                            UrlModel avatar2 = poiSimpleUserStruct.getAvatar();
                            if (avatar2 != null) {
                                uri = avatar2.getUri();
                            } else {
                                uri = null;
                            }
                            avatar.setUri(uri);
                        }
                        UrlModel avatar3 = basicInfo.getAvatar();
                        if (avatar3 != null) {
                            UrlModel avatar4 = poiSimpleUserStruct.getAvatar();
                            if (avatar4 != null) {
                                urlList = avatar4.getUrlList();
                            }
                            avatar3.setUrlList(urlList);
                        }
                        poiUgcFeedItemLIZJ.setAnonymous(true);
                    }
                    poiUgcFlowFeedView.LJLJI(poiUgcFeedItemLIZJ);
                }
            }

            @Override // X.C16FW, X.C16FU
            public final void LIZLLL(C16FJ params) throws Resources.NotFoundException {
                Long itemId;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                PoiUgcFeedItem poiUgcFeedItemLIZJ2;
                ReplyGroup replyGroup;
                PoiUgcFeedItem poiUgcFeedItemLIZJ3;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model = this.LIZ.getModel();
                if (model != null && (poiUgcFeedItemLIZJ3 = model.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ3.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId))) {
                    C1909120zff model2 = this.LIZ.getModel();
                    if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null && (replyGroup = poiUgcFeedItemLIZJ2.getReplyGroup()) != null) {
                        replyGroup.setReplyCntNum(params.LJ);
                    }
                    C1909120zff model3 = this.LIZ.getModel();
                    if (model3 != null && (poiUgcFeedItemLIZJ = model3.LIZJ()) != null) {
                        PoiUgcFlowFeedView poiUgcFlowFeedView = this.LIZ;
                        poiUgcFlowFeedView.LJJLI(poiUgcFeedItemLIZJ);
                        poiUgcFlowFeedView.LJJLIIIIJ(poiUgcFeedItemLIZJ);
                    }
                }
            }

            @Override // X.C16FU
            public final void LIZJ(C16FJ params) throws JSONException {
                Long itemId;
                Integer intOrNull;
                Integer num;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model = this.LIZ.getModel();
                if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId))) {
                    PoiUgcFlowFeedView poiUgcFlowFeedView = this.LIZ;
                    poiUgcFlowFeedView.getClass();
                    String str2 = params.LIZLLL;
                    if (str2 != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                    } else {
                        intOrNull = null;
                    }
                    String str3 = params.LIZJ;
                    if (str3 == null) {
                        return;
                    }
                    switch (str3.hashCode()) {
                        case -903623980:
                            if (!str3.equals("dislike_cancel")) {
                                return;
                            }
                            num = 4;
                            break;
                        case 3321751:
                            if (!str3.equals("like")) {
                                return;
                            }
                            num = 1;
                            break;
                        case 1190532130:
                            if (!str3.equals("like_cancel")) {
                                return;
                            }
                            num = 2;
                            break;
                        case 1671642405:
                            if (!str3.equals("dislike")) {
                                return;
                            }
                            num = 3;
                            break;
                        default:
                            return;
                    }
                    if (num == null) {
                        return;
                    }
                    poiUgcFlowFeedView.LJLJL(num.intValue(), intOrNull, null, false);
                }
            }
        };
    }

    public final C16F9 LJJLIL(String str, RecFood recFood, UrlModel urlModel) {
        String str2;
        List<String> urlList;
        TextView textView = (TextView) LJJJJZI(R.id.content);
        C16FQ c16fq = new C16FQ();
        c16fq.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D");
        c16fq.LIZ = 0;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str2 = urlList.get(0);
        } else {
            str2 = null;
        }
        c16fq.LIZJ = str2;
        c16fq.LIZLLL = DimensUtilKt.getDp(14);
        c16fq.LJ = DimensUtilKt.getDp(14);
        c16fq.LJFF = DimensUtilKt.getDp(4);
        c16fq.LJI = DimensUtilKt.getDp(4);
        c16fq.LJII = DimensUtilKt.getDp(4);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("recFoodId", recFood.getItemId());
        return new C16F9(textView, str, c16fq, linkedHashMap);
    }

    public final void LJL(int i, String str, String str2) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        String str3;
        Long itemId;
        Long itemId2;
        String str4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        C1909120zff model = getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        EventMapBuilder eventMapBuilderLJJLIIIJJIZ = LJJLIIIJJIZ(poiUgcFeedItemLIZJ);
        String str5 = "like";
        if (i == 1 || i == 3) {
            str3 = "like";
        } else {
            str3 = "cancel";
        }
        eventMapBuilderLJJLIIIJJIZ.appendParam("click_type", str3);
        eventMapBuilderLJJLIIIJJIZ.appendParam("if_dislike_exist", 1);
        eventMapBuilderLJJLIIIJJIZ.appendParam("comment_pic_status", str2);
        C1909120zff model2 = getModel();
        if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null) {
            itemId = poiUgcFeedItemLIZJ2.getItemId();
        } else {
            itemId = null;
        }
        PoiUgcFeedItem poiUgcFeedItem = PoiUgcCommentMobHelper.LIZIZ;
        if (poiUgcFeedItem != null) {
            itemId2 = poiUgcFeedItem.getItemId();
        } else {
            itemId2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(itemId, itemId2);
        String str6 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderLJJLIIIJJIZ.appendParam("is_hint_rate", str4);
        if (!Intrinsics.areEqual(PoiUgcCommentMobHelper.LIZ, Boolean.TRUE)) {
            str6 = "0";
        }
        eventMapBuilderLJJLIIIJJIZ.appendParam("is_first_click", str6);
        if (i != 1 && i != 2) {
            str5 = (i == 3 || i == 4) ? "dislike" : "";
        }
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS167S1100000_42(this, str5, 12));
        Map<String, String> mapBuilder = eventMapBuilderLJJLIIIJJIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1015880cQxLIZIZ.LIZJ(str, mapBuilder);
    }

    public final void LJJZ(final PoiUgcFeedItem poiUgcFeedItem, String str, boolean z) {
        RecFoodsDetailGroup recFoodExtra;
        boolean z2;
        List listSortedWith;
        final String str2;
        List<RecFood> listSortedWith2;
        List<String> impressionPhrase;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Object obj = new ClickableSpan() { // from class: X.08XU
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(ResUtilKt.getColor(R.color.__res_0x7f060245));
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                PoiUgcFlowFeedView poiUgcFlowFeedView = this.a;
                C1909120zff model = poiUgcFlowFeedView.getModel();
                if (model != null) {
                    poiUgcFeedItemLIZJ = model.LIZJ();
                } else {
                    poiUgcFeedItemLIZJ = null;
                }
                Map<String, String> mapBuilder = poiUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("click_comment_text_area", mapBuilder);
            }
        };
        int i = 0;
        spannableStringBuilder.setSpan(obj, 0, spannableStringBuilder.length(), 33);
        if (poiUgcFeedItem.getImpressionPhrase() != null && (!r0.isEmpty()) && (impressionPhrase = poiUgcFeedItem.getImpressionPhrase()) != null) {
            Iterator<T> it = impressionPhrase.iterator();
            while (it.hasNext()) {
                try {
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()).matcher(str);
                    while (matcher.find()) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f06023a)), matcher.start(), matcher.end(), 33);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.u.poi7", "hcon2te", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        ContentExtra contentExtra = poiUgcFeedItem.getContentExtra();
        if (contentExtra != null && (recFoodExtra = contentExtra.getRecFoodExtra()) != null) {
            List<RecFood> recFoods = recFoodExtra.getRecFoods();
            if (recFoods != null && !recFoods.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z3 = !z2;
            if (z3) {
                spannableStringBuilder.removeSpan(obj);
            }
            int length = z ? spannableStringBuilder.length() - 3 : spannableStringBuilder.length();
            List<RecFood> recFoods2 = recFoodExtra.getRecFoods();
            if (recFoods2 != null && (listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(recFoods2, new AComparatorS72S0000000_19(51))) != null) {
                for (RecFood recFood : listSortedWith2) {
                    int start = recFood.getStart();
                    int end = recFood.getEnd();
                    if (start < length) {
                        if (end > length) {
                            end = length;
                        }
                        spannableStringBuilder.setSpan(LJJLIL(spannableStringBuilder.subSequence(start, end).toString(), recFood, recFoodExtra.getRecFoodIcon()), start, end, 33);
                    }
                }
            }
            Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C16F9.class);
            if (spans != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(spans, new AComparatorS804S0100000_23(spannableStringBuilder, 3))) != null) {
                final int i2 = 0;
                for (Object obj2 : listSortedWith) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C16F9 c16f9 = (C16F9) obj2;
                    int spanStart = spannableStringBuilder.getSpanStart(c16f9);
                    int spanEnd = spannableStringBuilder.getSpanEnd(c16f9);
                    if (spanStart >= 0 && spanEnd >= 0) {
                        spannableStringBuilder.delete(spanStart, spanEnd);
                        c16f9.LIZ(spanStart, spannableStringBuilder);
                        int spanStart2 = spannableStringBuilder.getSpanStart(c16f9);
                        int spanEnd2 = spannableStringBuilder.getSpanEnd(c16f9);
                        if (spanStart2 >= 0 && spanEnd2 >= 0) {
                            Object obj3 = c16f9.LIZJ.get("recFoodId");
                            if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
                                str2 = "";
                            }
                            if (i == 0 && spanStart2 > 0) {
                                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08XU
                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint ds) {
                                        Intrinsics.checkNotNullParameter(ds, "ds");
                                        super.updateDrawState(ds);
                                        ds.setUnderlineText(false);
                                        ds.setColor(ResUtilKt.getColor(R.color.__res_0x7f060245));
                                    }

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View widget) {
                                        PoiUgcFeedItem poiUgcFeedItemLIZJ;
                                        Intrinsics.checkNotNullParameter(widget, "widget");
                                        PoiUgcFlowFeedView poiUgcFlowFeedView = this.a;
                                        C1909120zff model = poiUgcFlowFeedView.getModel();
                                        if (model != null) {
                                            poiUgcFeedItemLIZJ = model.LIZJ();
                                        } else {
                                            poiUgcFeedItemLIZJ = null;
                                        }
                                        Map<String, String> mapBuilder = poiUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                        C1002310c54.LIZJ("click_comment_text_area", mapBuilder);
                                    }
                                }, i, spanStart2, 33);
                            }
                            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.15XT
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    PoiUgcFeedItem poiUgcFeedItemLIZJ;
                                    ContentExtra contentExtra2;
                                    RecFoodsDetailGroup recFoodExtra2;
                                    String recFoodListData;
                                    Object objCreateFailure;
                                    ArrayList arrayList;
                                    String string;
                                    String strLIZ;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                        return;
                                    }
                                    PoiUgcFlowFeedView poiUgcFlowFeedView = this.a;
                                    int i4 = i2;
                                    String str3 = str2;
                                    PoiUgcFeedItem poiUgcFeedItem2 = poiUgcFeedItem;
                                    poiUgcFlowFeedView.getClass();
                                    PoiUgcFeedItem poiUgcFeedItemLIZJ2 = null;
                                    if (str3 != null && poiUgcFeedItem2 != null && (contentExtra2 = poiUgcFeedItem2.getContentExtra()) != null && (recFoodExtra2 = contentExtra2.getRecFoodExtra()) != null && (recFoodListData = recFoodExtra2.getRecFoodListData()) != null) {
                                        try {
                                            C15XF c15xf = (C15XF) GsonUtil.fromJson(recFoodListData, C15XF.class);
                                            if (c15xf != null) {
                                                List<C15X9> listLIZLLL = c15xf.LIZLLL();
                                                if (listLIZLLL != null) {
                                                    arrayList = new ArrayList();
                                                    for (Object obj4 : listLIZLLL) {
                                                        C14QA c14qaLIZJ = ((C15X9) obj4).LIZJ();
                                                        if (c14qaLIZJ != null && (strLIZ = c14qaLIZJ.LIZ()) != null) {
                                                            string = JSONObjectProtectorUtils.getString(new JSONObject(strLIZ), "item_id");
                                                        } else {
                                                            string = null;
                                                        }
                                                        if (Intrinsics.areEqual(string, str3)) {
                                                            arrayList.add(obj4);
                                                        }
                                                    }
                                                } else {
                                                    arrayList = null;
                                                }
                                                c15xf.LJ(arrayList);
                                                List<C15X9> listLIZLLL2 = c15xf.LIZLLL();
                                                if (listLIZLLL2 != null && !listLIZLLL2.isEmpty()) {
                                                    JsonObject jsonObject = new JsonObject();
                                                    jsonObject.addProperty("scene_type", Integer.valueOf(PoiMediaScene.SCENE_REC_FOOD.getScene()));
                                                    jsonObject.addProperty("video_style", Integer.valueOf(PoiVideoStyle.VIDEO_STYLE_LYNX.getStyle()));
                                                    jsonObject.add("track_data", poiUgcFlowFeedView.LJJZZI(poiUgcFeedItem2, i4));
                                                    jsonObject.add("page_data", GsonUtil.toJsonElement(c15xf));
                                                    Boolean bool = Boolean.FALSE;
                                                    jsonObject.addProperty("should_show_page_indicator", bool);
                                                    jsonObject.addProperty("should_show_scroll_guide", bool);
                                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(poiUgcFlowFeedView.getContext(), "//poi/open/media");
                                                    smartRouteBuildRoute.withParam("extra_poi_detail_player_data", jsonObject.toString());
                                                    smartRouteBuildRoute.withAnimation(R.anim.slide_in_right, 0);
                                                    smartRouteBuildRoute.open();
                                                }
                                            }
                                            objCreateFailure = Unit.INSTANCE;
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.new1.com3.f.u.poi7", "gotrec12foo1detpag", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        Result.m1865boximpl(objCreateFailure);
                                    }
                                    PoiUgcFlowFeedView poiUgcFlowFeedView2 = this.a;
                                    C1909120zff model = poiUgcFlowFeedView2.getModel();
                                    if (model != null) {
                                        poiUgcFeedItemLIZJ = model.LIZJ();
                                    } else {
                                        poiUgcFeedItemLIZJ = null;
                                    }
                                    Map<String, String> mapBuilder = poiUgcFlowFeedView2.LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                    C1002310c54.LIZJ("click_comment_text_area", mapBuilder);
                                    PoiUgcFlowFeedView poiUgcFlowFeedView3 = this.a;
                                    C1909120zff model2 = poiUgcFlowFeedView3.getModel();
                                    if (model2 != null) {
                                        poiUgcFeedItemLIZJ2 = model2.LIZJ();
                                    }
                                    Map<String, String> mapBuilder2 = poiUgcFlowFeedView3.LJJLIIIJJIZ(poiUgcFeedItemLIZJ2).builder();
                                    Intrinsics.checkNotNull(mapBuilder2);
                                    mapBuilder2.put("dish_rank", String.valueOf(i2 + 1));
                                    mapBuilder2.put("display_type", "subtitle");
                                    C1002310c54.LIZJ("click_comment_recommend_dish", mapBuilder2);
                                }
                            }, spanStart2, spanEnd2 - 1, 33);
                            i = spanEnd2;
                        }
                    }
                    i2 = i3;
                }
            }
            if (z3 && i != spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08XU
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                        ds.setColor(ResUtilKt.getColor(R.color.__res_0x7f060245));
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        PoiUgcFeedItem poiUgcFeedItemLIZJ;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        PoiUgcFlowFeedView poiUgcFlowFeedView = this.a;
                        C1909120zff model = poiUgcFlowFeedView.getModel();
                        if (model != null) {
                            poiUgcFeedItemLIZJ = model.LIZJ();
                        } else {
                            poiUgcFeedItemLIZJ = null;
                        }
                        Map<String, String> mapBuilder = poiUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("click_comment_text_area", mapBuilder);
                    }
                }, i, spannableStringBuilder.length(), 33);
                spannableStringBuilder.length();
            }
        }
        TextView textView = (TextView) LJJJJZI(R.id.content);
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x012c A[PHI: r9
      0x012c: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:21:0x012a, B:19:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIL(final boolean r66, final com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r67, final java.lang.String r68) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJLIL(boolean, com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(final com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r20, int r21, com.ss.android.ugc.aweme.poi.ugc.model.OperationType r22) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView.LJJJZ(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem, int, com.ss.android.ugc.aweme.poi.ugc.model.OperationType):void");
    }

    public final void LJJLIIJ(final boolean z, final PoiUgcFeedItem poiUgcFeedItem, final int i, final String str) throws JSONException {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f11133f).show();
            return;
        }
        Keva repo = Keva.getRepo("poi_repo");
        if (repo != null) {
            repo.storeBoolean("has_show_digg_tip", true);
        }
        if (AccountProxyService.userService().isLogin()) {
            LJLIL(z, poiUgcFeedItem, str);
        } else {
            AccountProxyService.showLogin(C2320308wI.LIZ(this), "poi_page", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback(z, str, i, poiUgcFeedItem) { // from class: X.16FR
                public final /* synthetic */ boolean b;
                public final /* synthetic */ PoiUgcFeedItem c;
                public final /* synthetic */ String d;

                {
                    this.c = poiUgcFeedItem;
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() throws JSONException {
                    this.a.LJLIL(this.b, this.c, this.d);
                }
            });
        }
    }

    public final void LJLJL(int i, Integer num, String str, boolean z) throws JSONException {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        int diggedCount;
        OperationType operationType;
        int diggedCount2;
        int diggedCount3;
        C1909120zff model = getModel();
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(false);
                            operationType = OperationType.BURY_RELATED;
                        } else {
                            return;
                        }
                    } else {
                        if (poiUgcFeedItemLIZJ.getHasContentDiggedByRequestUser()) {
                            if (num != null) {
                                diggedCount3 = num.intValue();
                            } else {
                                diggedCount3 = poiUgcFeedItemLIZJ.getDiggedCount() - 1;
                            }
                            poiUgcFeedItemLIZJ.setDiggedCount(Math.max(0, diggedCount3));
                        }
                        poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(false);
                        poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(true);
                        operationType = OperationType.BURY_RELATED;
                    }
                } else {
                    poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(false);
                    if (num != null) {
                        diggedCount2 = num.intValue();
                    } else {
                        diggedCount2 = poiUgcFeedItemLIZJ.getDiggedCount() - 1;
                    }
                    poiUgcFeedItemLIZJ.setDiggedCount(Math.max(0, diggedCount2));
                    operationType = OperationType.DIGG_RELATED;
                }
            } else {
                poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(true);
                poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(false);
                if (num != null) {
                    diggedCount = num.intValue();
                } else {
                    diggedCount = poiUgcFeedItemLIZJ.getDiggedCount() + 1;
                }
                poiUgcFeedItemLIZJ.setDiggedCount(diggedCount);
                operationType = OperationType.DIGG_RELATED;
            }
            if (operationType != null) {
                if (z) {
                    EventBusWrapper.post(new C16FD(operationType.ordinal(), poiUgcFeedItemLIZJ, str));
                } else {
                    updateUgcItemEvent(new C16FD(operationType.ordinal(), poiUgcFeedItemLIZJ, str));
                }
            }
        }
    }
}
