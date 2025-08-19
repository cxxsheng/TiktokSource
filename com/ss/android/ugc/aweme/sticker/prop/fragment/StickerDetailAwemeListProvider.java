package com.ss.android.ugc.aweme.sticker.prop.fragment;

import X.AbstractC1331620keD;
import X.C1331510ke2;
import X.C1331520ke3;
import X.C1331750keQ;
import X.C1331810keW;
import X.C1332300kfJ;
import X.C1338580kpR;
import X.InterfaceC1477705jg;
import Y.AObjectS507S0100000_28;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.CoverLabelModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailItemSimplify;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailPageRequestOpt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public class StickerDetailAwemeListProvider extends DetailAwemeListFragment.MultiTypeDetailAwemeListProvider {
    public String creationId;
    public String enterFrom = "prop_page";
    public boolean mCanRecordFirstCoverShow;
    public long mFirstFrameTime;
    public boolean mHasRecordFirstCoverShow;
    public boolean mIsLeaveDetailPage;
    public String mPreviousPage;
    public String propId;
    public String searchParams;
    public String stickerFrom;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
        DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i) {
        return false;
    }

    public boolean canRecordFirstCoverShow() {
        return this.mCanRecordFirstCoverShow;
    }

    public StickerDetailAwemeListProvider() {
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanGroupIndex() {
        return new Function5() { // from class: X.0keY
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                Integer num3 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                Boolean bool2 = (Boolean) obj5;
                int i = 0;
                if (!bool.booleanValue() || num3.intValue() != AbstractC1331840keZ.A) {
                    if (bool2.booleanValue() && num3.intValue() == 20000) {
                        int iIntValue = num.intValue();
                        if (iIntValue > 0) {
                            if (bool.booleanValue()) {
                                iIntValue--;
                                i = 1;
                            }
                            int iIntValue2 = i + (iIntValue / num2.intValue());
                            if (iIntValue % num2.intValue() != 0) {
                                iIntValue2++;
                            }
                            return Integer.valueOf(iIntValue2);
                        }
                    } else if (num3.intValue() != AbstractC1331840keZ.A && num3.intValue() != 20000) {
                        int iIntValue3 = num.intValue() + 1;
                        if (bool.booleanValue()) {
                            iIntValue3--;
                            i = 1;
                        }
                        int iIntValue4 = i + (iIntValue3 / num2.intValue());
                        if (iIntValue3 % num2.intValue() != 0) {
                            iIntValue4++;
                        }
                        return Integer.valueOf(iIntValue4);
                    }
                }
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanIndex() {
        return new Function5() { // from class: X.0keX
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                Integer num3 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                Boolean bool2 = (Boolean) obj5;
                if ((bool.booleanValue() && num3.intValue() == AbstractC1331840keZ.A) || ((bool2.booleanValue() && num3.intValue() == 20000) || num3.intValue() == AbstractC1331840keZ.A || num3.intValue() == 20000)) {
                    return 0;
                }
                int iIntValue = num.intValue();
                if (bool.booleanValue()) {
                    iIntValue--;
                }
                return Integer.valueOf(iIntValue % num2.intValue());
            }
        };
    }

    public StickerDetailAwemeListProvider setCreationId(String str) {
        this.creationId = str;
        return this;
    }

    public StickerDetailAwemeListProvider setEnterFrom(String str) {
        this.enterFrom = str;
        return this;
    }

    public StickerDetailAwemeListProvider setFirstFrameTime(long j) {
        this.mFirstFrameTime = j;
        return this;
    }

    public void setIsLeaveDetailPage(boolean z) {
        this.mIsLeaveDetailPage = z;
    }

    public StickerDetailAwemeListProvider setPropId(String str) {
        this.propId = str;
        return this;
    }

    public StickerDetailAwemeListProvider setSearchParams(String str) {
        this.searchParams = str;
        return this;
    }

    public StickerDetailAwemeListProvider setStickerFrom(String str) {
        this.stickerFrom = str;
        return this;
    }

    public StickerDetailAwemeListProvider(String str) {
        this.mPreviousPage = str;
    }

    public void setCanRecordFirstCoverShow(boolean z) {
        this.mCanRecordFirstCoverShow = z;
        if (this.mHasRecordFirstCoverShow && !this.mIsLeaveDetailPage) {
            C1338580kpR.LJ().end(new PropDetailFirstFramePerformanceMonitor(this.creationId), "first_cover_render", "first_cover_render");
        }
    }

    public static /* synthetic */ Unit LIZ(StickerDetailAwemeListProvider stickerDetailAwemeListProvider) {
        if (!stickerDetailAwemeListProvider.mHasRecordFirstCoverShow) {
            stickerDetailAwemeListProvider.mHasRecordFirstCoverShow = true;
            if (stickerDetailAwemeListProvider.mCanRecordFirstCoverShow && !stickerDetailAwemeListProvider.mIsLeaveDetailPage) {
                C1338580kpR.LJ().end(new PropDetailFirstFramePerformanceMonitor(stickerDetailAwemeListProvider.creationId), "first_cover_render", "first_cover_render");
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public int getDetailAwemeViewType(int i, Aweme aweme) {
        return super.getDetailAwemeViewType(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter baseListPresenter;
        if (PropDetailPageRequestOpt.LIZ()) {
            baseListPresenter = new C1331810keW();
            Log.d("hykk", "getPresenter");
        } else {
            baseListPresenter = new BaseListPresenter();
        }
        baseListPresenter.bindModel(new C1332300kfJ(this.mPreviousPage, this.propId, this.mFirstFrameTime, this.stickerFrom));
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme) {
        Long lValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        if (aweme.getMusic() != null) {
            lValueOf = Long.valueOf(aweme.getMusic().getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("prop_id", this.propId);
        c1331750keQ.getClass();
        String str = "";
        eventMapBuilderNewBuilder.appendParam("tag_id", "");
        eventMapBuilderNewBuilder.appendParam("rank_index", 0);
        eventMapBuilderNewBuilder.appendParam("process_id", c1331750keQ.LIZLLL);
        String str2 = this.searchParams;
        if (str2 != null) {
            str = str2;
        }
        eventMapBuilderNewBuilder.appendParam("search_params", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerDetailAwemeListProvider", "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerDetailAwemeListProvider", "getJumpToVideoParam", "(Lcom/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment$DetailJumpParam;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Lcom/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment$DetailJumpParam;", "0");
        c1331750keQ.LIZ = "from_sticker";
        c1331750keQ.LIZIZ = "sticker_id";
        c1331750keQ.LIZJ = this.enterFrom;
        c1331750keQ.LJIIIIZZ = this.stickerFrom;
        c1331750keQ.LJII = this.searchParams;
        return c1331750keQ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup viewGroup, int i, final String str, final InterfaceC1477705jg interfaceC1477705jg) throws Throwable {
        final AObjectS507S0100000_28 aObjectS507S0100000_28 = new AObjectS507S0100000_28(this, 13);
        if (((Boolean) PropDetailItemSimplify.LIZ.getValue()).booleanValue()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2bfc, viewGroup, false);
            return new C1331520ke3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg, aObjectS507S0100000_28) { // from class: X.0ke7
                public final Function0<Unit> w;
                public final Lazy x;

                @Override // X.AbstractC874340YBp
                public final boolean o2(String str2, Video video) {
                    Intrinsics.checkNotNullParameter(video, "video");
                    return false;
                }

                @Override // X.C1331520ke3
                public final boolean s2() {
                    return C331101Ac.LIZ;
                }

                @Override // X.C1331520ke3
                public final void t2() {
                    Function0<Unit> function0 = this.w;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                public static void z2(DuxTextView duxTextView, int i2) {
                    duxTextView.setBackground(null);
                    duxTextView.setEllipsize(null);
                    duxTextView.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                    duxTextView.setText((CharSequence) null);
                    duxTextView.setVisibility(0);
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 == 4) {
                                        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextReverse));
                                        String MEDIUM = FontName.MEDIUM;
                                        Intrinsics.checkNotNullExpressionValue(MEDIUM, "MEDIUM");
                                        C0X0R.LJFF(duxTextView, MEDIUM);
                                        duxTextView.setBackgroundResource(R.drawable.__res_0x7f08173a);
                                        return;
                                    }
                                    return;
                                }
                                duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextReverse));
                                String MEDIUM2 = FontName.MEDIUM;
                                Intrinsics.checkNotNullExpressionValue(MEDIUM2, "MEDIUM");
                                C0X0R.LJFF(duxTextView, MEDIUM2);
                                duxTextView.setBackgroundResource(R.drawable.__res_0x7f08173b);
                                return;
                            }
                            duxTextView.setText(R.string.__res_0x7f114fcf);
                            duxTextView.setMaxEms(12);
                            C1214150hak.LJI(duxTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#18181b"));
                            String MEDIUM3 = FontName.MEDIUM;
                            Intrinsics.checkNotNullExpressionValue(MEDIUM3, "MEDIUM");
                            C0X0R.LJFF(duxTextView, MEDIUM3);
                            duxTextView.setBackgroundResource(R.drawable.__res_0x7f081739);
                            return;
                        }
                        duxTextView.setText(R.string.__res_0x7f114fc4);
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.white));
                        duxTextView.setBackgroundResource(R.drawable.__res_0x7f080f30);
                        String REGULAR = FontName.REGULAR;
                        Intrinsics.checkNotNullExpressionValue(REGULAR, "REGULAR");
                        C0X0R.LJFF(duxTextView, REGULAR);
                        return;
                    }
                    duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                    String REGULAR2 = FontName.REGULAR;
                    Intrinsics.checkNotNullExpressionValue(REGULAR2, "REGULAR");
                    C0X0R.LJFF(duxTextView, REGULAR2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1331520ke3
                public final void r2(int i2, Aweme aweme, boolean z) {
                    List<CoverLabelModel> list;
                    CoverLabelModel coverLabelModel;
                    String labelText;
                    CoverLabelModel coverLabelModel2;
                    super.r2(i2, aweme, z);
                    if (aweme == null) {
                        return;
                    }
                    Object value = this.x.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    DuxTextView duxTextView = (DuxTextView) value;
                    if (aweme.isEffectDesigner()) {
                        z2(duxTextView, 3);
                        duxTextView.setText(duxTextView.getContext().getString(R.string.__res_0x7f112a6d));
                        return;
                    }
                    IHotSpotFeedService.Companion.getClass();
                    if (C1331610keC.LIZJ.LIZ((Aweme) this.a)) {
                        C19PN c19pn = this.s;
                        if (c19pn != null) {
                            c19pn.bind((Aweme) this.a);
                        }
                        FrameLayout frameLayout = this.r;
                        if (frameLayout == null) {
                            return;
                        }
                        frameLayout.setVisibility(0);
                        return;
                    }
                    if (aweme.coverLabels != null && (!r0.isEmpty()) && (list = aweme.coverLabels) != null && (coverLabelModel = list.get(0)) != null && coverLabelModel.getLabelType() == 1) {
                        z2(duxTextView, 4);
                        List<CoverLabelModel> coverLabels = aweme.getCoverLabels();
                        if (coverLabels != null && (coverLabelModel2 = coverLabels.get(0)) != null) {
                            labelText = coverLabelModel2.getLabelText();
                        } else {
                            labelText = null;
                        }
                        duxTextView.setText(labelText);
                        C1339010kq8.LJIIIIZZ(aweme, i2);
                        return;
                    }
                    if (aweme.getOriginAuthor() != null) {
                        z2(duxTextView, 2);
                        if (TextUtils.isEmpty(aweme.getLabelOriginAuthorText())) {
                            return;
                        }
                        duxTextView.setText(aweme.getLabelOriginAuthorText());
                        return;
                    }
                    List<CoverLabelModel> list2 = aweme.coverLabels;
                    if ((list2 == null || list2.isEmpty()) && aweme.getMusicStarter() == null && aweme.getOriginAuthor() == null && aweme.getIsTop() == 1) {
                        List<AwemeTextLabelModel> textTopLabels = aweme.getTextTopLabels();
                        if (textTopLabels != null && textTopLabels.size() > 0) {
                            z2(duxTextView, 0);
                            Object value2 = this.x.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            AwemeTextLabelModel awemeTextLabelModel = textTopLabels.get(0);
                            Intrinsics.checkNotNullExpressionValue(awemeTextLabelModel, "get(...)");
                            w2((TextView) value2, awemeTextLabelModel);
                            return;
                        }
                        z2(duxTextView, 1);
                        return;
                    }
                    duxTextView.setVisibility(8);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, interfaceC1477705jg);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    Intrinsics.checkNotNullParameter(str, "eventLabel");
                    this.w = aObjectS507S0100000_28;
                    this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 639));
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0b00, viewGroup, false);
        return new C1331510ke2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, str, interfaceC1477705jg, aObjectS507S0100000_28) { // from class: X.0kdz
            public final Function0<Unit> y;

            @Override // X.AbstractC874340YBp
            public final boolean o2(String str2, Video video) {
                return false;
            }

            @Override // X.C1331510ke2
            public final boolean s2() {
                return C331101Ac.LIZ;
            }

            @Override // X.C1331510ke2
            public final void t2() {
                this.y.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1331510ke2
            public final void r2(int i2, Aweme aweme, boolean z) {
                super.r2(i2, aweme, z);
                if (aweme.isEffectDesigner()) {
                    this.n.setText(R.string.__res_0x7f112a6d);
                    this.n.setVisibility(0);
                } else if (C2389021IXh.LIZIZ.shouldShowLabelInDetailPageAB() && IHotSpotFeedService.CC.getHotspotLabelHelper().LIZ((Aweme) this.a)) {
                    this.u.bind((Aweme) this.a);
                    this.f3211t.setVisibility(0);
                } else if (aweme.getCoverLabels() != null && aweme.getCoverLabels().size() > 0 && aweme.getCoverLabels().get(0).getLabelType() == 1) {
                    this.o.setVisibility(0);
                    this.o.setText(aweme.getCoverLabels().get(0).getLabelText());
                    C1339010kq8.LJIIIIZZ(aweme, i2);
                }
                if (aweme.getOriginAuthor() != null) {
                    this.f3210m.setVisibility(0);
                    if (!TextUtils.isEmpty(aweme.getLabelOriginAuthorText())) {
                        this.f3210m.setText(aweme.getLabelOriginAuthorText());
                    }
                    this.k.setVisibility(4);
                    return;
                }
                if ((aweme.getCoverLabels() != null && aweme.getCoverLabels().size() != 0) || aweme.getMusicStarter() != null || aweme.getOriginAuthor() != null || aweme.getIsTop() != 1) {
                    return;
                }
                if (aweme.getTextTopLabels() != null && aweme.getTextTopLabels().size() > 0) {
                    this.l.setVisibility(0);
                    this.k.setVisibility(8);
                    u2(this.l, aweme.getTextTopLabels().get(0));
                } else {
                    this.l.setVisibility(8);
                    this.k.setVisibility(0);
                }
            }

            {
                this.y = aObjectS507S0100000_28;
            }
        };
    }
}
