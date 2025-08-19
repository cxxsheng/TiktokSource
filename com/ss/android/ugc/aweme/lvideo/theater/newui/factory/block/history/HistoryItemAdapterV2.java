package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history;

import X.C09IG;
import X.C09II;
import X.C09IL;
import X.C09IM;
import X.C09IO;
import X.C2392609Iz;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.exp.SearchLVContainerExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntHistoryInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterHistorySchema;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryArea;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.playlet.PlayletInjectService;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PayInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class HistoryItemAdapterV2 extends ListAdapter<EntItemStruct, BaseHolderV2> {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Fragment b;
    public final C09IG c;
    public String d;
    public final List<String> e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HistoryItemAdapterV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        EntItemStruct item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return C09IL.LIZIZ(item).getValue();
    }

    public final void LLLLIL(EntTheaterBlockStruct blockStruct) {
        String awemeId;
        long jIntValue;
        int iIntValue;
        Integer num;
        Integer progress;
        Intrinsics.checkNotNullParameter(blockStruct, "blockStruct");
        this.d = GsonUtil.toJson(blockStruct.getLogPb());
        ArrayList arrayList = new ArrayList();
        ((ArrayList) this.e).clear();
        List<EntItemStruct> itemList = blockStruct.getItemList();
        if (itemList != null) {
            arrayList.addAll(itemList);
            for (EntItemStruct entItemStruct : itemList) {
                if (entItemStruct.getAweme() != null) {
                    EntHistoryInfo historyInfo = entItemStruct.getHistoryInfo();
                    if (historyInfo != null && (progress = historyInfo.getProgress()) != null) {
                        jIntValue = progress.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    double d = jIntValue * 0.01d;
                    Aweme aweme = entItemStruct.getAweme();
                    if (aweme != null && (num = aweme.duration) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    double d2 = d * iIntValue;
                    IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
                    Aweme aweme2 = entItemStruct.getAweme();
                    Intrinsics.checkNotNull(aweme2);
                    String aid = aweme2.getAid();
                    Intrinsics.checkNotNull(aid);
                    Aweme aweme3 = entItemStruct.getAweme();
                    Intrinsics.checkNotNull(aweme3);
                    iRelatedVideoServiceLIZ.LJJIZ((long) d2, aweme3, aid);
                }
                EntHistoryInfo historyInfo2 = entItemStruct.getHistoryInfo();
                String awemeId2 = null;
                if (historyInfo2 != null) {
                    awemeId = historyInfo2.getAwemeId();
                } else {
                    awemeId = null;
                }
                if (!TextUtils.isEmpty(awemeId)) {
                    List<String> list = this.e;
                    EntHistoryInfo historyInfo3 = entItemStruct.getHistoryInfo();
                    if (historyInfo3 != null) {
                        awemeId2 = historyInfo3.getAwemeId();
                    }
                    Intrinsics.checkNotNull(awemeId2);
                    ((ArrayList) list).add(awemeId2);
                }
            }
        }
        if (blockStruct.getHistoryHasMore()) {
            EntItemStruct entItemStruct2 = new EntItemStruct();
            entItemStruct2.setItemType(Integer.valueOf(EntBannerItemType.HISTORY_MORE.getValue()));
            arrayList.add(entItemStruct2);
        }
        submitList(arrayList);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public final void onCurrentListChanged(List<EntItemStruct> previousList, List<EntItemStruct> currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        C09IG c09ig = this.c;
        if (c09ig != null) {
            c09ig.o1(previousList, currentList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryItemAdapterV2(Fragment fragment, C09IG c09ig) {
        super(C09IO.LIZ);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.c = c09ig;
        new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 29));
        this.e = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BaseHolderV2 holder = (BaseHolderV2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        EntItemStruct item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        EntItemStruct data = item;
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        holder.d = data;
        holder.e = i;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, holder, data, 119));
        holder.h2(data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, X.09IF] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C09IM c09im = EntBannerItemType.Companion;
        Integer numValueOf = Integer.valueOf(i);
        c09im.getClass();
        int i2 = C09II.LIZ[C09IM.LIZ(numValueOf).ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                final Fragment fragment = this.b;
                return new BaseHolderV2(parent, fragment) { // from class: X.09IH
                    @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                    public final void h2(EntItemStruct data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        EnsureManager.ensureNotReachHere(new Throwable(), "TheaterHistoryItem type miss match", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", String.valueOf(data.getItemType()))));
                    }

                    {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        FrameLayout frameLayout = new FrameLayout(parent.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(0, 0));
                        super(fragment, frameLayout);
                    }
                };
            }
            final Fragment fragment2 = this.b;
            final String str = this.d;
            final List<String> list = this.e;
            return new BaseHolderV2(fragment2, str, parent, list) { // from class: X.09IR
                public final String g;
                public final List<String> h;
                public DuxTextView i;
                public DuxTextView j;
                public DuxTextView k;
                public DuxTextView l;

                /* renamed from: m, reason: collision with root package name */
                public DuxImageView f1321m;
                public TextView n;
                public ConstraintLayout o;
                public LinearLayout p;
                public final View q;

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final String getDisplayItemKey() {
                    Integer itemType;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("history_type_");
                    EntItemStruct entItemStruct = this.d;
                    String strLIZ = null;
                    if (entItemStruct != null) {
                        itemType = entItemStruct.getItemType();
                    } else {
                        itemType = null;
                    }
                    sb.append(itemType);
                    sb.append('_');
                    EntItemStruct entItemStruct2 = this.d;
                    if (entItemStruct2 != null) {
                        strLIZ = C09IL.LIZ(entItemStruct2);
                    }
                    sb.append(strLIZ);
                    return StringBuilderCache.release(sb);
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void h2(EntItemStruct data) {
                    ViewGroup.LayoutParams layoutParams;
                    FrameLayout.LayoutParams layoutParams2;
                    DuxImageView duxImageView;
                    ViewGroup.LayoutParams layoutParams3;
                    UrlModel cover;
                    int i3;
                    EntHistoryInfo historyInfo;
                    Integer itemType;
                    LVideoBriefStruct lVideoBriefStruct;
                    EpisodeInfoStructNew episodeInfoStructNew;
                    Integer itemType2;
                    LVideoBriefStruct lVideoBriefStruct2;
                    EpisodeInfoStructNew episodeInfoStructNew2;
                    String albumId;
                    EntHistoryInfo historyInfo2;
                    EntHistoryInfo historyInfo3;
                    String updateText;
                    String watchText;
                    String str2;
                    String title;
                    List listSplit$default;
                    int iRoundToInt;
                    ViewGroup.LayoutParams layoutParams4;
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.o = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_card);
                    this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_v3);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o;
                    String episodeId = null;
                    if (C019E.LIZ() && this.h.size() == 1) {
                        LinearLayout linearLayout = this.p;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        ConstraintLayout constraintLayout = this.o;
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(8);
                        }
                        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_title_v3);
                        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_subtitle_v3);
                        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_desc_v3);
                        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_tag_v3);
                        this.f1321m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_cover_v3);
                        LinearLayout linearLayout2 = this.p;
                        if (linearLayout2 != null && (layoutParams4 = linearLayout2.getLayoutParams()) != null) {
                            layoutParams4.width = C1539540q3Z.LJI() - C1539540q3Z.LIZ(32.0f);
                        }
                        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_continue_play_v3);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_card_v3);
                    } else {
                        LinearLayout linearLayout3 = this.p;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(8);
                        }
                        ConstraintLayout constraintLayout2 = this.o;
                        if (constraintLayout2 != null) {
                            constraintLayout2.setVisibility(0);
                        }
                        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_title);
                        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_subtitle);
                        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_desc);
                        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_tag_v2);
                        this.f1321m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_cover);
                        if (IPadUIService.LIZ.getInstance().LIZ() && (duxImageView = this.f1321m) != null && (layoutParams3 = duxImageView.getLayoutParams()) != null) {
                            layoutParams3.width = -1;
                            layoutParams3.height = -1;
                        }
                        ConstraintLayout constraintLayout3 = this.o;
                        if (constraintLayout3 != null) {
                            layoutParams = constraintLayout3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof FrameLayout.LayoutParams) {
                            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            if (layoutParams2 != null) {
                                layoutParams2.rightMargin = C1539540q3Z.LIZ(8.0f);
                            }
                        } else {
                            layoutParams2 = null;
                        }
                        ConstraintLayout constraintLayout4 = this.o;
                        if (constraintLayout4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, layoutParams2);
                        }
                        this.n = null;
                    }
                    if (LVTheaterLargeFontAdaptationExp.LIZ()) {
                        if (!IPadUIService.LIZ.getInstance().LIZ()) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                if (layoutParams5 != null) {
                                    layoutParams5.width = C1111104Gc.LIZIZ(105);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams5);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                            }
                            DuxImageView duxImageView2 = this.f1321m;
                            if (duxImageView2 != null) {
                                ViewGroup.LayoutParams layoutParams6 = duxImageView2.getLayoutParams();
                                if (layoutParams6 != null) {
                                    layoutParams6.width = C1111104Gc.LIZIZ(105);
                                    layoutParams6.height = C1111104Gc.LIZIZ(60);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams6);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                            }
                        }
                        DuxTextView duxTextView = this.l;
                        if (duxTextView != null) {
                            ViewGroup.LayoutParams layoutParams7 = duxTextView.getLayoutParams();
                            if (layoutParams7 != null) {
                                if (PlayletInjectService.LIZJ().LIZIZ() == FontMode.SCALE_100) {
                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                } else {
                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                                layoutParams7.height = iRoundToInt;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams7);
                                C1111104Gc.LIZJ(duxTextView, 10.0f);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        }
                        DuxTextView duxTextView2 = this.k;
                        if (duxTextView2 != null) {
                            C1111104Gc.LIZJ(duxTextView2, 11.0f);
                        }
                        DuxTextView duxTextView3 = this.i;
                        if (duxTextView3 != null) {
                            C1111104Gc.LIZJ(duxTextView3, 15.0f);
                        }
                        DuxTextView duxTextView4 = this.j;
                        if (duxTextView4 != null) {
                            C1111104Gc.LIZJ(duxTextView4, 12.0f);
                        }
                        TextView textView = this.n;
                        if (textView != null) {
                            C1111104Gc.LIZJ(textView, 13.0f);
                        }
                    }
                    this.itemView.requestLayout();
                    EntItemBaseInfo baseInfo = data.getBaseInfo();
                    DuxTextView duxTextView5 = this.i;
                    if (duxTextView5 != null) {
                        if (baseInfo != null && (title = baseInfo.getTitle()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) title, new String[]{" "}, false, 1, 2, (Object) null)) != null && (!listSplit$default.isEmpty())) {
                            str2 = (String) listSplit$default.get(0);
                        } else {
                            str2 = null;
                        }
                        duxTextView5.setText(str2);
                    }
                    IPadUIService.Companion companion = IPadUIService.LIZ;
                    if (companion.getInstance().LIZ()) {
                        companion.getInstance().LJII(this.itemView, this.o, this.q);
                    }
                    DuxTextView duxTextView6 = this.j;
                    String str3 = "";
                    if (duxTextView6 != null) {
                        EntHistoryInfo historyInfo4 = data.getHistoryInfo();
                        if (historyInfo4 == null || (watchText = historyInfo4.getWatchText()) == null) {
                            watchText = "";
                        }
                        duxTextView6.setText(watchText);
                    }
                    DuxTextView duxTextView7 = this.k;
                    if (duxTextView7 != null) {
                        EntHistoryInfo historyInfo5 = data.getHistoryInfo();
                        if (historyInfo5 != null && (updateText = historyInfo5.getUpdateText()) != null) {
                            str3 = updateText;
                        }
                        duxTextView7.setText(str3);
                    }
                    DuxTextView duxTextView8 = this.j;
                    if (duxTextView8 != null) {
                        duxTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060198));
                    }
                    DuxTextView duxTextView9 = this.k;
                    if (duxTextView9 != null) {
                        duxTextView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.ConstTextInverse));
                    }
                    DuxTextView duxTextView10 = this.i;
                    if (duxTextView10 != null) {
                        duxTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.TextPrimary));
                    }
                    if (baseInfo != null) {
                        cover = baseInfo.getCover();
                    } else {
                        cover = null;
                    }
                    if (this.f1321m != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                        DisplayMetrics displayMetrics = C09IS.LIZ;
                        DuxImageView duxImageView3 = this.f1321m;
                        Intrinsics.checkNotNull(duxImageView3);
                        lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(duxImageView3));
                        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
                        lightenImageRequestBuilderLoad.LJIJJ = new C1109004Fh();
                        lightenImageRequestBuilderLoad.intoImageView(this.f1321m);
                        C2398109Lc c2398109Lc = new C2398109Lc(LVImageScene.THEATER_HISTORY);
                        EntItemStruct entItemStruct = this.d;
                        if (entItemStruct != null && (historyInfo3 = entItemStruct.getHistoryInfo()) != null) {
                            albumId = historyInfo3.getAlbumId();
                        } else {
                            albumId = null;
                        }
                        c2398109Lc.LIZIZ = albumId;
                        EntItemStruct entItemStruct2 = this.d;
                        if (entItemStruct2 != null && (historyInfo2 = entItemStruct2.getHistoryInfo()) != null) {
                            episodeId = historyInfo2.getEpisodeId();
                        }
                        c2398109Lc.LIZJ = episodeId;
                        c2398109Lc.LIZLLL = true;
                        C2398209Ld.LIZ(lightenImageRequestBuilderLoad, c2398109Lc);
                    }
                    C09IN c09in = new Object() { // from class: X.09IN
                    };
                    DuxTextView duxTextView11 = this.l;
                    c09in.getClass();
                    if (duxTextView11 != null) {
                        int i4 = C09IK.LIZ[C09IL.LIZIZ(data).ordinal()];
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3 || (historyInfo = data.getHistoryInfo()) == null) {
                                    ViewExtensionsKt.makeGone(duxTextView11);
                                } else if ((historyInfo.getLVideoLabel() == 0 || historyInfo.getLVideoLabel() == 1) && historyInfo.getHasUpdate()) {
                                    duxTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView11.getContext(), R.color.ConstTextInverse));
                                    duxTextView11.setBackgroundTintList(ContextCompat.getColorStateList(duxTextView11.getContext(), R.color.__res_0x7f060035));
                                    duxTextView11.setText("有更新");
                                    duxTextView11.setVisibility(0);
                                } else {
                                    C939703f6.LIZ(historyInfo.getLVideoLabel(), duxTextView11);
                                    if (duxTextView11.getVisibility() != 0 && (itemType2 = data.getItemType()) != null && itemType2.intValue() == 1 && (lVideoBriefStruct2 = data.getLVideoBriefStruct()) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && episodeInfoStructNew2.cornerMarkV2 == 8) {
                                        duxTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView11.getContext(), R.color.ConstTextInverse));
                                        duxTextView11.setBackground(ContextCompat.getDrawable(duxTextView11.getContext(), R.drawable.__res_0x7f0843eb));
                                        duxTextView11.setText("已解锁");
                                        duxTextView11.setVisibility(0);
                                    } else if (duxTextView11.getVisibility() != 0 && (itemType = data.getItemType()) != null && itemType.intValue() == 1 && (lVideoBriefStruct = data.getLVideoBriefStruct()) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.cornerMarkV2 == 9) {
                                        duxTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView11.getContext(), R.color.TextReverse));
                                        duxTextView11.setBackground(ContextCompat.getDrawable(duxTextView11.getContext(), R.drawable.__res_0x7f084419));
                                        duxTextView11.setText("专属会员");
                                        duxTextView11.setVisibility(0);
                                    }
                                }
                            } else if (data.getHistoryInfo() == null) {
                                ViewExtensionsKt.makeGone(duxTextView11);
                            } else {
                                ViewExtensionsKt.makeGone(duxTextView11);
                            }
                        } else {
                            LiveOuterService.LLLLLLIL().LJZL();
                            C941340aUj.LIZ.bindLiveBusinessHistoryTag(duxTextView11, data);
                        }
                    }
                    View view = this.q;
                    int i5 = R.drawable.__res_0x7f0844ab;
                    if (view != null) {
                        Intrinsics.checkNotNull(view);
                        Context context = view.getContext();
                        if (TiktokSkinHelper.isNightMode()) {
                            i3 = R.drawable.__res_0x7f0844ab;
                        } else {
                            i3 = R.drawable.__res_0x7f0844aa;
                        }
                        view.setForeground(ContextCompat.getDrawable(context, i3));
                    }
                    DuxImageView duxImageView4 = this.f1321m;
                    if (duxImageView4 != null) {
                        Intrinsics.checkNotNull(duxImageView4);
                        Context context2 = duxImageView4.getContext();
                        if (!TiktokSkinHelper.isNightMode()) {
                            i5 = R.drawable.__res_0x7f0844aa;
                        }
                        duxImageView4.setForeground(ContextCompat.getDrawable(context2, i5));
                    }
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void l2(CardContextState contextState, C09HB cardCallback) {
                    String mobMsg;
                    String strLIZ;
                    String awemeId;
                    EntBannerItemType entBannerItemTypeLIZIZ;
                    EntHistoryInfo historyInfo;
                    String str2;
                    String str3;
                    String title;
                    String albumId;
                    String albumId2;
                    String episodeId;
                    Long lValueOf;
                    Integer numValueOf2;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    LVideoBriefStruct lVideoBriefStruct;
                    EpisodeInfoStructNew episodeInfoStructNew;
                    LVideoBriefStruct lVideoBriefStruct2;
                    EpisodeInfoStructNew episodeInfoStructNew2;
                    EntItemBaseInfo baseInfo;
                    EntHistoryInfo historyInfo2;
                    EntBannerItemType entBannerItemTypeLIZIZ2;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
                    EntItemStruct entItemStruct = this.d;
                    String strI2 = i2();
                    String strJ2 = j2();
                    int i3 = this.e;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("module", TrackUtils.Module.MAIN_HISTORY_V2.getValue());
                    eventMapBuilderNewBuilder.appendParam("enter_from", strI2);
                    eventMapBuilderNewBuilder.appendParam("previous_page", strJ2);
                    PayInfo payInfo = null;
                    if (entItemStruct != null && (entBannerItemTypeLIZIZ2 = C09IL.LIZIZ(entItemStruct)) != null) {
                        mobMsg = entBannerItemTypeLIZIZ2.getMobMsg();
                    } else {
                        mobMsg = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("spu_type", mobMsg);
                    if (entItemStruct != null) {
                        strLIZ = C09IL.LIZ(entItemStruct);
                    } else {
                        strLIZ = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("spu_id", strLIZ);
                    if (entItemStruct != null && (historyInfo2 = entItemStruct.getHistoryInfo()) != null) {
                        awemeId = historyInfo2.getAwemeId();
                    } else {
                        awemeId = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
                    eventMapBuilderNewBuilder.appendParam("rank", i3);
                    C09G0.LIZIZ(eventMapBuilderNewBuilder, entItemStruct);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_content_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "mobHistoryItemShow", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
                    EntItemStruct entItemStruct2 = this.d;
                    if (entItemStruct2 != null) {
                        entBannerItemTypeLIZIZ = C09IL.LIZIZ(entItemStruct2);
                    } else {
                        entBannerItemTypeLIZIZ = null;
                    }
                    if (entBannerItemTypeLIZIZ == EntBannerItemType.LONG_VIDEO) {
                        EntItemStruct entItemStruct3 = this.d;
                        if (entItemStruct3 != null) {
                            historyInfo = entItemStruct3.getHistoryInfo();
                        } else {
                            historyInfo = null;
                        }
                        TrackUtils.Module module = TrackUtils.Module.History;
                        String str9 = this.g;
                        C09HI c09hiK2 = k2();
                        if (c09hiK2 != null) {
                            str2 = c09hiK2.g;
                        } else {
                            str2 = null;
                        }
                        C09HI c09hiK22 = k2();
                        if (c09hiK22 != null) {
                            str3 = c09hiK22.h;
                        } else {
                            str3 = null;
                        }
                        EntItemStruct entItemStruct4 = this.d;
                        if (entItemStruct4 != null && (baseInfo = entItemStruct4.getBaseInfo()) != null) {
                            title = baseInfo.getTitle();
                        } else {
                            title = null;
                        }
                        if (historyInfo != null) {
                            albumId = historyInfo.getAlbumId();
                            if (albumId == null) {
                                albumId = historyInfo.getEpisodeId();
                            }
                            albumId2 = historyInfo.getAlbumId();
                            episodeId = historyInfo.getEpisodeId();
                        } else {
                            albumId = null;
                            albumId2 = null;
                            episodeId = null;
                        }
                        EntItemStruct entItemStruct5 = this.d;
                        if (entItemStruct5 != null && (lVideoBriefStruct2 = entItemStruct5.getLVideoBriefStruct()) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null) {
                            lValueOf = Long.valueOf(episodeInfoStructNew2.episodeType);
                        } else {
                            lValueOf = null;
                        }
                        if (historyInfo != null) {
                            numValueOf2 = Integer.valueOf(historyInfo.getLVideoLabel());
                        } else {
                            numValueOf2 = null;
                        }
                        C09HI c09hiK23 = k2();
                        if (c09hiK23 != null) {
                            str4 = c09hiK23.a;
                        } else {
                            str4 = null;
                        }
                        C09HI c09hiK24 = k2();
                        if (c09hiK24 != null) {
                            str5 = c09hiK24.b;
                        } else {
                            str5 = null;
                        }
                        C09HI c09hiK25 = k2();
                        if (c09hiK25 != null) {
                            str6 = c09hiK25.c;
                        } else {
                            str6 = null;
                        }
                        C09HI c09hiK26 = k2();
                        if (c09hiK26 != null) {
                            str7 = c09hiK26.d;
                        } else {
                            str7 = null;
                        }
                        C09HI c09hiK27 = k2();
                        if (c09hiK27 != null) {
                            str8 = c09hiK27.e;
                        } else {
                            str8 = null;
                        }
                        EntItemStruct entItemStruct6 = this.d;
                        if (entItemStruct6 != null && (lVideoBriefStruct = entItemStruct6.getLVideoBriefStruct()) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                            payInfo = episodeInfoStructNew.payInfo;
                        }
                        TrackUtils.LJIIJ(module, null, str2, str3, title, false, albumId, 25, lValueOf, albumId2, episodeId, numValueOf2, str9, str4, null, "history", str5, str6, str7, str8, payInfo, null, null, 12615714);
                    }
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void m2(EntItemStruct data, View view) {
                    String schema;
                    String mobMsg;
                    String awemeId;
                    EntHistoryInfo historyInfo;
                    String awemeId2;
                    String albumId;
                    String episodeId;
                    String str2;
                    String str3;
                    String albumId2;
                    String albumId3;
                    String episodeId2;
                    Long lValueOf;
                    Integer numValueOf2;
                    PayInfo payInfo;
                    EpisodeInfoStructNew episodeInfoStructNew;
                    EpisodeInfoStructNew episodeInfoStructNew2;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(view, "view");
                    EntItemBaseInfo baseInfo = data.getBaseInfo();
                    if (baseInfo != null && (schema = baseInfo.getSchema()) != null) {
                        C09HI c09hiK2 = k2();
                        if (c09hiK2 != null) {
                            c09hiK2.el1(this.c);
                        }
                        String strI2 = i2();
                        String strJ2 = j2();
                        int i3 = this.e;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("module", TrackUtils.Module.MAIN_HISTORY_V2.getValue());
                        eventMapBuilderNewBuilder.appendParam("enter_from", strI2);
                        eventMapBuilderNewBuilder.appendParam("previous_page", strJ2);
                        EntBannerItemType entBannerItemTypeLIZIZ = C09IL.LIZIZ(data);
                        C09HE c09he = null;
                        if (entBannerItemTypeLIZIZ != null) {
                            mobMsg = entBannerItemTypeLIZIZ.getMobMsg();
                        } else {
                            mobMsg = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("spu_type", mobMsg);
                        eventMapBuilderNewBuilder.appendParam("spu_id", C09IL.LIZ(data));
                        EntHistoryInfo historyInfo2 = data.getHistoryInfo();
                        if (historyInfo2 != null) {
                            awemeId = historyInfo2.getAwemeId();
                        } else {
                            awemeId = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
                        eventMapBuilderNewBuilder.appendParam("rank", i3);
                        C09G0.LIZIZ(eventMapBuilderNewBuilder, data);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_content_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "mobHistoryItemClick", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
                        if (C09IL.LIZIZ(data) == EntBannerItemType.LONG_VIDEO) {
                            EntHistoryInfo historyInfo3 = data.getHistoryInfo();
                            TrackUtils.Module module = TrackUtils.Module.History;
                            String str4 = this.g;
                            C09HI c09hiK22 = k2();
                            if (c09hiK22 != null) {
                                str2 = c09hiK22.g;
                            } else {
                                str2 = null;
                            }
                            C09HI c09hiK23 = k2();
                            if (c09hiK23 != null) {
                                str3 = c09hiK23.h;
                            } else {
                                str3 = null;
                            }
                            if (historyInfo3 != null) {
                                albumId2 = historyInfo3.getAlbumId();
                                if (albumId2 == null) {
                                    albumId2 = historyInfo3.getEpisodeId();
                                }
                                albumId3 = historyInfo3.getAlbumId();
                                episodeId2 = historyInfo3.getEpisodeId();
                            } else {
                                albumId2 = null;
                                albumId3 = null;
                                episodeId2 = null;
                            }
                            LVideoBriefStruct lVideoBriefStruct = data.getLVideoBriefStruct();
                            if (lVideoBriefStruct != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null) {
                                lValueOf = Long.valueOf(episodeInfoStructNew2.episodeType);
                            } else {
                                lValueOf = null;
                            }
                            if (historyInfo3 != null) {
                                numValueOf2 = Integer.valueOf(historyInfo3.getLVideoLabel());
                            } else {
                                numValueOf2 = null;
                            }
                            LVideoBriefStruct lVideoBriefStruct2 = data.getLVideoBriefStruct();
                            if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null) {
                                payInfo = episodeInfoStructNew.payInfo;
                            } else {
                                payInfo = null;
                            }
                            TrackUtils.LJIIIZ(module, null, str2, str3, null, null, null, null, false, albumId2, 25, lValueOf, albumId3, episodeId2, numValueOf2, str4, null, "history", payInfo, null, 590018);
                        }
                        Aweme aweme = data.getAweme();
                        String str5 = "";
                        if ((aweme == null || (awemeId2 = aweme.getAid()) == null) && ((historyInfo = data.getHistoryInfo()) == null || (awemeId2 = historyInfo.getAwemeId()) == null)) {
                            awemeId2 = "";
                        }
                        FragmentActivity activity = this.a.getActivity();
                        if (activity != null) {
                            int i4 = C09J2.f1322m;
                            String strLIZIZ = C09HG.LIZIZ(C09HG.LIZ(C09HG.LIZLLL(schema, "history_card_click"), awemeId2), this.h);
                            EntHistoryInfo historyInfo4 = data.getHistoryInfo();
                            if (historyInfo4 == null || (albumId = historyInfo4.getAlbumId()) == null) {
                                albumId = "";
                            }
                            String strLIZJ = C09HG.LIZJ(strLIZIZ, albumId);
                            EntHistoryInfo historyInfo5 = data.getHistoryInfo();
                            if (historyInfo5 != null && (episodeId = historyInfo5.getEpisodeId()) != null) {
                                str5 = episodeId;
                            }
                            String strLIZ = C09J7.LIZ(C09HG.LJ(TheaterScene.TheaterHistory.getValue(), C09HG.LJFF(strLIZJ, str5)), data);
                            if (!SearchLVContainerExp.LIZ()) {
                                strLIZ = C09HG.LJI(strLIZ);
                            }
                            C09HI c09hiK24 = k2();
                            if (c09hiK24 != null) {
                                c09he = new C09HE(c09hiK24);
                            }
                            C09HG.LJIIIIZZ(activity, strLIZ, c09he);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment2, C19405010pB.LIZJ(R.layout.__res_0x7f0d236e, parent));
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(list, "aidList");
                    this.g = str;
                    this.h = list;
                    this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_card);
                }
            };
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            final Fragment fragment3 = this.b;
            callResult.value = new BaseHolderV2(parent, fragment3) { // from class: X.09IF
                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final String getDisplayItemKey() {
                    return "history_more_arrow";
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void h2(EntItemStruct data) {
                    AppCompatTextView appCompatTextView;
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (LVTheaterLargeFontAdaptationExp.LIZ() && (appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_more_tv)) != null) {
                        appCompatTextView.setTextSize(2, 12.0f);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment3, C19405010pB.LIZJ(R.layout.__res_0x7f0d2370, parent));
                    Intrinsics.checkNotNullParameter(fragment3, "fragment");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void l2(CardContextState contextState, C09HB cardCallback) {
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
                    C09IE.LIZIZ(HistoryArea.RIGHT_BUTTON, i2(), j2());
                }

                @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2
                public final void m2(EntItemStruct data, View view) {
                    int i3;
                    C09HE c09he;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(view, "view");
                    C09IE.LIZ(HistoryArea.RIGHT_BUTTON, i2(), j2());
                    C09HI c09hiK2 = k2();
                    if (c09hiK2 != null) {
                        c09hiK2.el1(TrackUtils.Module.MAIN_HISTORY_V2);
                    }
                    FragmentActivity activity = this.a.getActivity();
                    Lazy lazy = TheaterHistorySchema.LIZ;
                    String strI2 = i2();
                    C09HI c09hiK22 = k2();
                    if (c09hiK22 != null) {
                        i3 = c09hiK22.j;
                    } else {
                        i3 = 0;
                    }
                    String strLIZ = TheaterHistorySchema.LIZ(i3, strI2);
                    C09HI c09hiK23 = k2();
                    if (c09hiK23 != null) {
                        c09he = new C09HE(c09hiK23);
                    } else {
                        c09he = null;
                    }
                    C09HG.LJIIIIZZ(activity, strLIZ, c09he);
                }
            };
        }
        return (RecyclerView.ViewHolder) callScope.getCallResult().value;
    }
}
