package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C2227308hI;
import X.InterfaceC916550Zqk;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.NoticeCommentHelperServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.GrayFrameLayout;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import com.ss.android.ugc.aweme.hotspot.hotflow.view.HotSpotNewMultiAvatarView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class HotSearchViewPointViewHolder extends EzViewHolder<HotViewPointItem> {
    public ViewGroup a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;
    public HotSpotNewMultiAvatarView e;
    public DuxTextView f;
    public SmartAvatarImageView g;
    public DuxTextView h;
    public SmartAvatarImageView i;
    public DuxTextView j;
    public SmartAvatarImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f10421m;
    public GrayFrameLayout n;
    public GrayFrameLayout o;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 468));
    public String q;
    public String r;

    public final HotSearchViewPointViewModel i2() {
        return (HotSearchViewPointViewModel) this.p.getValue();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        j2("hotspot_opinion_show");
    }

    public final void j2(String str) {
        String previousPage;
        String sentenceId;
        String sentence;
        String sentenceId2;
        String sentence2;
        String searchParam;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        HotSearchCommentParam hotSearchCommentParam = i2().h;
        String hotspotParam = null;
        if (hotSearchCommentParam != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        HotSearchCommentParam hotSearchCommentParam2 = i2().h;
        if (hotSearchCommentParam2 != null) {
            sentenceId = hotSearchCommentParam2.getSentenceId();
        } else {
            sentenceId = null;
        }
        eventMapBuilderNewBuilder.appendParam("ac_sentence_id", sentenceId);
        HotSearchCommentParam hotSearchCommentParam3 = i2().h;
        if (hotSearchCommentParam3 != null) {
            sentence = hotSearchCommentParam3.getSentence();
        } else {
            sentence = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", sentence);
        HotSearchCommentParam hotSearchCommentParam4 = i2().h;
        if (hotSearchCommentParam4 != null) {
            sentenceId2 = hotSearchCommentParam4.getSentenceId();
        } else {
            sentenceId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_sentence_id", sentenceId2);
        HotSearchCommentParam hotSearchCommentParam5 = i2().h;
        if (hotSearchCommentParam5 != null) {
            sentence2 = hotSearchCommentParam5.getSentence();
        } else {
            sentence2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_trending_topic", sentence2);
        HotSearchCommentParam hotSearchCommentParam6 = i2().h;
        if (hotSearchCommentParam6 != null) {
            searchParam = hotSearchCommentParam6.getSearchParam();
        } else {
            searchParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
        eventMapBuilderNewBuilder.appendParam("tab_name", "ai_summary");
        eventMapBuilderNewBuilder.appendParam("opinion_rank", getPosition());
        HotSearchCommentParam hotSearchCommentParam7 = i2().h;
        if (hotSearchCommentParam7 != null) {
            hotspotParam = hotSearchCommentParam7.getHotspotParam();
        }
        eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
        eventMapBuilderNewBuilder.appendParam("opinion_detail", this.q);
        eventMapBuilderNewBuilder.appendParam("opinion_id", this.r);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchViewPointViewHolder", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchViewPointViewHolder", "mobViewPointEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ua_res_0x7f0ac7dd);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4up_res_0x7f0ac7ec);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4um_res_0x7f0ac7e9);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4uq_res_0x7f0ac7ed);
        this.e = (HotSpotNewMultiAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4t__res_0x7f0ac7d9);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4uk_res_0x7f0ac7e7);
        this.g = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4t__res_0x7f0ac7da);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ub_res_0x7f0ac7de);
        this.i = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4t__res_0x7f0ac7db);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ue_res_0x7f0ac7e1);
        this.k = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4t__res_0x7f0ac7dc);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4uh_res_0x7f0ac7e4);
        this.f10421m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4uo_res_0x7f0ac7eb);
        this.n = (GrayFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ul_res_0x7f0ac7e8);
        this.o = (GrayFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4un_res_0x7f0ac7ea);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1618, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void h2(Comment comment, DuxTextView duxTextView, SmartAvatarImageView smartAvatarImageView) {
        UrlModel avatarThumb;
        int width;
        int height = 0;
        if (duxTextView != null) {
            duxTextView.setText(NoticeCommentHelperServiceImpl.LIZIZ().getDisplayText(comment, false));
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLFII(duxTextView, CommentColorMode.MODE_LIGHT_OR_DARK);
        User user = comment.getUser();
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
        lightenImageRequestBuilderLoad.callerId("hotspot_discussion");
        if (smartAvatarImageView != null) {
            width = smartAvatarImageView.getWidth();
            height = smartAvatarImageView.getHeight();
        } else {
            width = 0;
        }
        lightenImageRequestBuilderLoad.resize(width, height);
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(HotViewPointItem hotViewPointItem, int i, List list) {
        String strIsGray;
        TextPaint paint;
        TextPaint paint2;
        TextPaint paint3;
        float fMeasureText;
        TextPaint paint4;
        String strIsGray2;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        Comment comment;
        ArrayList<Comment> comments;
        Comment comment2;
        ViewGroup.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        Comment comment3;
        DuxTextView duxTextView;
        int iIntValue;
        String strValueOf;
        String str;
        HotViewPointItem item = hotViewPointItem;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.q = item.getViewpoint();
        this.r = item.getViewpointId();
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            duxTextView2.setText(String.valueOf(i + 1));
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            duxTextView3.setText(item.getViewpoint());
        }
        Integer commentCount = item.getCommentCount();
        boolean z = true;
        if (commentCount != null && commentCount.intValue() > 0 && (duxTextView = this.f) != null) {
            Context context = getContext();
            Integer commentCount2 = item.getCommentCount();
            if (commentCount2 != null) {
                iIntValue = commentCount2.intValue();
            } else {
                iIntValue = 0;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Object[] objArr = new Object[2];
            if (iIntValue >= 100000000) {
                strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(iIntValue / 1.0E8f)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            } else if (iIntValue >= 10000) {
                strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(iIntValue / 10000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            } else {
                strValueOf = String.valueOf(iIntValue);
            }
            objArr[0] = strValueOf;
            if (iIntValue >= 100000000) {
                str = "亿";
            } else if (iIntValue < 10000) {
                str = "";
            } else {
                str = "万";
            }
            objArr[1] = str;
            String string = context.getString(R.string.__res_0x7f113a26, objArr);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxTextView.setText(string);
        }
        ArrayList<List<String>> avatarList = item.getAvatarList();
        if (avatarList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(avatarList, 10));
            Iterator<List<String>> it = avatarList.iterator();
            while (it.hasNext()) {
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) it.next());
                if (objFirstOrNull == null) {
                    objFirstOrNull = "";
                }
                arrayList.add(objFirstOrNull);
            }
            HotSpotNewMultiAvatarView hotSpotNewMultiAvatarView = this.e;
            if (hotSpotNewMultiAvatarView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(hotSpotNewMultiAvatarView);
            }
            HotSpotNewMultiAvatarView hotSpotNewMultiAvatarView2 = this.e;
            if (hotSpotNewMultiAvatarView2 != null) {
                if (arrayList.isEmpty()) {
                    ViewUtils.LJIILIIL(hotSpotNewMultiAvatarView2, 8);
                } else {
                    List listTake = CollectionsKt___CollectionsKt.take(arrayList, 3);
                    if (listTake.size() < 3) {
                        ViewUtils.LJIILIIL(hotSpotNewMultiAvatarView2, 8);
                    }
                    ViewUtils.LJIILIIL(hotSpotNewMultiAvatarView2, 0);
                    int size = listTake.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str2 = (String) listTake.get(i2);
                        AvatarWithBorderView avatarWithBorderView = new AvatarWithBorderView(hotSpotNewMultiAvatarView2.getContext());
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(UnitUtils.dp2px(19.0d), UnitUtils.dp2px(19.0d));
                        marginLayoutParams.leftMargin = UnitUtils.dp2px(12.0d) * i2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarWithBorderView, marginLayoutParams);
                        avatarWithBorderView.setBorderColor(R.color.BGPrimary);
                        RoundingParams roundingParams = avatarWithBorderView.getHierarchy().getRoundingParams();
                        if (roundingParams != null) {
                            roundingParams.setBorderWidth(UIUtils.dip2Px(hotSpotNewMultiAvatarView2.getContext(), 1.5f));
                        }
                        FrescoHelper.bindImage((RemoteImageView) avatarWithBorderView, str2);
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str2));
                        FrescoHelper.LJIJ(urlModel, new InterfaceC916550Zqk() { // from class: X.0Xh2
                            @Override // X.InterfaceC916550Zqk
                            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            }

                            @Override // X.InterfaceC916550Zqk
                            public final void onFailure(Exception exc) {
                                booleanRef.element = true;
                            }
                        });
                        if (!booleanRef.element) {
                            hotSpotNewMultiAvatarView2.addView(avatarWithBorderView);
                        }
                    }
                }
            }
        }
        ArrayList<Comment> comments2 = item.getComments();
        if (comments2 != null && (comment3 = (Comment) CollectionsKt___CollectionsKt.getOrNull(comments2, 0)) != null) {
            h2(comment3, this.h, this.g);
        }
        ArrayList<Comment> comments3 = item.getComments();
        if (comments3 != null && comments3.size() == 1) {
            DuxTextView duxTextView4 = this.j;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
            SmartAvatarImageView smartAvatarImageView = this.i;
            if (smartAvatarImageView != null) {
                smartAvatarImageView.setVisibility(8);
            }
            ViewGroup viewGroup = this.f10421m;
            if (viewGroup != null) {
                layoutParams3 = viewGroup.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams4.addRule(3, R.id._4ub_res_0x7f0ac7de);
            } else {
                return;
            }
        }
        ArrayList<Comment> comments4 = item.getComments();
        if (comments4 != null && comments4.size() >= 2 && (comments = item.getComments()) != null && (comment2 = (Comment) CollectionsKt___CollectionsKt.getOrNull(comments, 1)) != null) {
            h2(comment2, this.j, this.i);
        }
        ArrayList<Comment> comments5 = item.getComments();
        if (comments5 != null && comments5.size() >= 3) {
            ViewGroup viewGroup2 = this.f10421m;
            if (viewGroup2 != null) {
                layoutParams = viewGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.addRule(3, R.id._4uh_res_0x7f0ac7e4);
                DuxTextView duxTextView5 = this.l;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(0);
                }
                SmartAvatarImageView smartAvatarImageView2 = this.k;
                if (smartAvatarImageView2 != null) {
                    smartAvatarImageView2.setVisibility(0);
                }
                ArrayList<Comment> comments6 = item.getComments();
                if (comments6 != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(comments6, 2)) != null) {
                    h2(comment, this.l, this.k);
                }
            } else {
                return;
            }
        }
        HotSearchCommentParam hotSearchCommentParam = i2().h;
        if (hotSearchCommentParam != null) {
            strIsGray = hotSearchCommentParam.isGray();
        } else {
            strIsGray = null;
        }
        if (!Intrinsics.areEqual(strIsGray, ProfileManager.VERSION)) {
            HotSearchCommentParam hotSearchCommentParam2 = i2().h;
            if (hotSearchCommentParam2 != null) {
                strIsGray2 = hotSearchCommentParam2.isGray();
            } else {
                strIsGray2 = null;
            }
            if (!Intrinsics.areEqual(strIsGray2, "true")) {
                z = false;
            }
        }
        GrayFrameLayout grayFrameLayout = this.n;
        if (grayFrameLayout != null) {
            grayFrameLayout.setShouldUseGrayStyle(z);
        }
        GrayFrameLayout grayFrameLayout2 = this.o;
        if (grayFrameLayout2 != null) {
            grayFrameLayout2.setShouldUseGrayStyle(z);
        }
        if (z) {
            DuxTextView duxTextView6 = this.b;
            if (duxTextView6 != null) {
                duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c0));
            }
            DuxTextView duxTextView7 = this.c;
            if (duxTextView7 != null) {
                duxTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c0));
            }
        } else {
            String str3 = HotSpotUtils.LIZ;
            Pair pair = TuplesKt.to(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF6600")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF333E")));
            DuxTextView duxTextView8 = this.b;
            float fMeasureText2 = 0.0f;
            if (duxTextView8 != null && (paint3 = duxTextView8.getPaint()) != null) {
                DuxTextView duxTextView9 = this.b;
                if (duxTextView9 != null && (paint4 = duxTextView9.getPaint()) != null) {
                    fMeasureText = paint4.measureText("观点");
                } else {
                    fMeasureText = 0.0f;
                }
                paint3.setShader(new LinearGradient(0.0f, 0.0f, fMeasureText, 0.0f, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), Shader.TileMode.CLAMP));
            }
            DuxTextView duxTextView10 = this.c;
            if (duxTextView10 != null && (paint = duxTextView10.getPaint()) != null) {
                DuxTextView duxTextView11 = this.c;
                if (duxTextView11 != null && (paint2 = duxTextView11.getPaint()) != null) {
                    fMeasureText2 = paint2.measureText(ProfileManager.VERSION);
                }
                paint.setShader(new LinearGradient(0.0f, 0.0f, fMeasureText2, 0.0f, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), Shader.TileMode.CLAMP));
            }
            DuxTextView duxTextView12 = this.b;
            if (duxTextView12 != null) {
                duxTextView12.setTextColor(((Number) pair.getFirst()).intValue());
            }
            DuxTextView duxTextView13 = this.c;
            if (duxTextView13 != null) {
                duxTextView13.setTextColor(((Number) pair.getFirst()).intValue());
            }
        }
        int iDp2px = DuxUnitExtensionKt.dp2px(8);
        if (i == 0) {
            ViewGroup viewGroup3 = this.a;
            if (viewGroup3 != null) {
                UIUtils.updateLayoutMargin(viewGroup3, iDp2px, 0, iDp2px, 0);
            }
        } else {
            ViewGroup viewGroup4 = this.a;
            if (viewGroup4 != null) {
                UIUtils.updateLayoutMargin(viewGroup4, iDp2px, iDp2px, iDp2px, 0);
            }
        }
        ViewGroup viewGroup5 = this.a;
        if (viewGroup5 != null) {
            ViewExtensionKt.LIZJ(viewGroup5, new ALambdaS497S0200000_24(item, this, 111));
        }
    }
}
