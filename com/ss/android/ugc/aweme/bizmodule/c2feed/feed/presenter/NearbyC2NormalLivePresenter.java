package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC992160boh;
import X.AbstractC997870bxu;
import X.C1009520cGh;
import X.C2226908hE;
import X.C507640Jol;
import X.C787530Uo8;
import X.C794060Uyf;
import X.C831750WdG;
import X.C847603Ct;
import X.C972830bJW;
import X.C982350bYs;
import X.C985030bdC;
import X.C986050beq;
import X.C997920bxz;
import X.InterfaceC985000bd9;
import X.InterfaceC997190bwo;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view.NearbyC2ProductInfoView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view.NearbyC2ProductPriceInfoView;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.ugc.aweme.GrouponDualRoomInfoStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import com.ss.ugc.aweme.SubTitleInfoStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class NearbyC2NormalLivePresenter extends AbstractC992160boh {
    public View A;
    public DuxTextView B;
    public View C;
    public NearbyC2ProductInfoView D;
    public C787530Uo8 E;
    public final Lazy F;
    public TextView n;
    public View o;
    public DuxTextView p;
    public LinearLayout q;
    public View r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC997870bxu f8719t;
    public C2CardCoverBottomTagView u;
    public View v;
    public TextView w;
    public SmartImageView x;
    public View y;
    public NearbyC2ProductPriceInfoView z;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final Aweme LJJ() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    public final Room LJJIIJ() {
        Aweme awemeLJJ = LJJ();
        if (awemeLJJ != null) {
            return AwemeUtilsKt.LIZ(awemeLJJ);
        }
        return null;
    }

    public final NearbyVideoAttribute.NearbyTags LJJIIJZLJL() {
        NearbyVideoAttribute.GrouponExpressModule grouponExpressModuleLJJI = LJJI();
        if (grouponExpressModuleLJJI != null) {
            return grouponExpressModuleLJJI.b;
        }
        return null;
    }

    public final void LJIJJ() {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        TextView textView;
        AbstractC997870bxu abstractC997870bxu = this.f8719t;
        if (abstractC997870bxu != null && (aweme = abstractC997870bxu.g) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && nearbyVideoAttribute.hasAdTag && (textView = abstractC997870bxu.f) != null) {
            ViewExtensionsKt.LJIIIIZZ(textView);
        }
    }

    public final NearbyVideoAttribute.GrouponExpressModule LJJI() {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null) {
            return nearbyVideoAttribute.grouponExpressModule;
        }
        return null;
    }

    public final C2226908hE LJJIFFI() {
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;
        SubTitleInfoStruct subTitleInfo;
        UrlStruct firstIcon;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        UrlModel urlModel;
        NearbyVideoAttribute.NearbyTags nearbyTagsLJJIIJZLJL = LJJIIJZLJL();
        if (nearbyTagsLJJIIJZLJL != null && (grouponTagStruct = nearbyTagsLJJIIJZLJL.c) != null && (urlModel = grouponTagStruct.a) != null) {
            NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
            return NearbyFeedPreloadManager.LJIIIIZZ(urlModel);
        }
        Aweme awemeLJJ = LJJ();
        if (awemeLJJ != null && (grouponDualRoomInfoStruct = awemeLJJ.grouponDualRoomInfoStruct) != null && (subTitleInfo = grouponDualRoomInfoStruct.getSubTitleInfo()) != null && (firstIcon = subTitleInfo.getFirstIcon()) != null) {
            return C997920bxz.LIZ(firstIcon);
        }
        return null;
    }

    public final String LJJII() {
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;
        SubTitleInfoStruct subTitleInfo;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        String str;
        NearbyVideoAttribute.NearbyTags nearbyTagsLJJIIJZLJL = LJJIIJZLJL();
        if (nearbyTagsLJJIIJZLJL != null && (grouponTagStruct = nearbyTagsLJJIIJZLJL.c) != null && (grouponTextStruct = grouponTagStruct.b) != null && (str = grouponTextStruct.a) != null) {
            return str;
        }
        Aweme awemeLJJ = LJJ();
        if (awemeLJJ != null && (grouponDualRoomInfoStruct = awemeLJJ.grouponDualRoomInfoStruct) != null && (subTitleInfo = grouponDualRoomInfoStruct.getSubTitleInfo()) != null) {
            return subTitleInfo.getFirstTag();
        }
        return null;
    }

    public final String LJJIII() {
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;
        SubTitleInfoStruct subTitleInfo;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        String str;
        NearbyVideoAttribute.NearbyTags nearbyTagsLJJIIJZLJL = LJJIIJZLJL();
        if (nearbyTagsLJJIIJZLJL != null && (grouponTagStruct = nearbyTagsLJJIIJZLJL.e) != null && (grouponTextStruct = grouponTagStruct.b) != null && (str = grouponTextStruct.a) != null) {
            return str;
        }
        Aweme awemeLJJ = LJJ();
        if (awemeLJJ != null && (grouponDualRoomInfoStruct = awemeLJJ.grouponDualRoomInfoStruct) != null && (subTitleInfo = grouponDualRoomInfoStruct.getSubTitleInfo()) != null) {
            return subTitleInfo.getTitle();
        }
        return null;
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        Aweme aweme;
        InterfaceC985000bd9 interfaceC985000bd9LIZ;
        super.onViewDetachedFromWindow();
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && aweme.isNearbyClientShow && (interfaceC985000bd9LIZ = C847603Ct.LIZIZ.LIZ(this.c.q0().LJI)) != null) {
            interfaceC985000bd9LIZ.cU(aweme);
        }
    }

    public final void LJJIIZ() {
        NearbyVideoAttribute.GrouponExpressModule grouponExpressModuleLJJI;
        String title;
        Room roomLIZ;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        int i;
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct;
        Aweme aweme;
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct2;
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (grouponDualRoomInfoStruct2 = aweme.grouponDualRoomInfoStruct) != null) {
                duxTextView.setMaxLines(RangesKt___RangesKt.coerceAtLeast(grouponDualRoomInfoStruct2.getTitleLimitLine(), 1));
            }
            DuxTextView duxTextView2 = this.s;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            Aweme awemeLJJ = LJJ();
            NearbyVideoAttribute.GrouponTextStruct grouponTextStruct2 = null;
            if ((awemeLJJ == null || (grouponDualRoomInfoStruct = awemeLJJ.grouponDualRoomInfoStruct) == null || (title = grouponDualRoomInfoStruct.getTitle()) == null) && ((grouponExpressModuleLJJI = LJJI()) == null || (grouponTextStruct = grouponExpressModuleLJJI.a) == null || (title = grouponTextStruct.a) == null)) {
                Aweme awemeLJJ2 = LJJ();
                if (awemeLJJ2 != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJ2)) != null) {
                    title = roomLIZ.getTitle();
                } else {
                    title = null;
                }
            }
            if (C1009520cGh.LIZ(title)) {
                DuxTextView duxTextView3 = this.s;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                }
                DuxTextView duxTextView4 = this.s;
                if (duxTextView4 != null) {
                    duxTextView4.setText(title);
                }
                NearbyVideoAttribute.GrouponExpressModule grouponExpressModuleLJJI2 = LJJI();
                if (grouponExpressModuleLJJI2 != null) {
                    grouponTextStruct2 = grouponExpressModuleLJJI2.a;
                }
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
                if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                    i = R.dimen.__res_0x7f07089e;
                } else {
                    i = R.dimen.__res_0x7f0708a1;
                }
                C2TextStyleLoader.LIZ(duxTextView, grouponTextStruct2, C2TextStyleLoader.LIZJ(R.color.TextReverse, false, Integer.valueOf(i), NearbyLargeFontModeCompat.LIZ()), true, NearbyLargeFontModeCompat.LIZ());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2NormalLivePresenter(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(319));
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0i);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.plf);
        this.p = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2q__res_0x7f0abac5);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwq);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwt);
        this.z = (NearbyC2ProductPriceInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxg);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw_);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cww);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwv);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ipu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxf);
        this.D = (NearbyC2ProductInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwy);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwx);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxk);
        this.f8719t = (AbstractC997870bxu) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r1e);
        this.u = (C2CardCoverBottomTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv__res_0x7f0a170e);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4o5_res_0x7f0ac708);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2l8_res_0x7f0ab9f7);
        this.x = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m88);
        C986050beq c986050beq = C982350bYs.LIZ;
        if (c986050beq != null) {
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int dpInt = UtilityKotlinExtentionsKt.getDpInt(c986050beq.LIZ());
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(dpInt, UtilityKotlinExtentionsKt.getDpInt(c986050beq.LIZ() - 2), dpInt, dpInt);
        }
        if (NearbyLargeFontModeCompat.LIZ()) {
            float fLIZ = C831750WdG.LIZ();
            View view = this.v;
            if (view != null && view.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18 * fLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x051b  */
    @Override // X.AbstractC992160boh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C988120biB r14) {
        /*
            Method dump skipped, instructions count: 2014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2NormalLivePresenter.LJII(X.0biB):void");
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData2;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData3;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData4;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData5;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData6;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData7;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData8;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        C787530Uo8 c787530Uo8LIZ = C794060Uyf.LIZ(fragment);
        this.E = c787530Uo8LIZ;
        if (c787530Uo8LIZ != null && (mutableLiveData8 = c787530Uo8LIZ.a) != null) {
            mutableLiveData8.observe(fragment, new C507640Jol(new ALambdaS907S0100000_23(this, 225)));
        }
        C787530Uo8 c787530Uo8 = this.E;
        if (c787530Uo8 != null && (mutableLiveData7 = c787530Uo8.d) != null) {
            mutableLiveData7.observe(fragment, new C507640Jol(new ALambdaS903S0100000_19(this, 424)));
        }
        C787530Uo8 c787530Uo82 = this.E;
        if (c787530Uo82 != null && (mutableLiveData6 = c787530Uo82.e) != null) {
            mutableLiveData6.observe(fragment, new C507640Jol(new ALambdaS903S0100000_19(this, 425)));
        }
        C787530Uo8 c787530Uo83 = this.E;
        if (c787530Uo83 != null && (mutableLiveData5 = c787530Uo83.f) != null) {
            mutableLiveData5.observe(fragment, new C507640Jol(new ALambdaS903S0100000_19(this, 426)));
        }
        C787530Uo8 c787530Uo84 = this.E;
        if (c787530Uo84 != null && (mutableLiveData4 = c787530Uo84.b) != null) {
            mutableLiveData4.observe(fragment, new C507640Jol(new ALambdaS907S0100000_23(this, 226)));
        }
        C787530Uo8 c787530Uo85 = this.E;
        if (c787530Uo85 != null && (mutableLiveData3 = c787530Uo85.c) != null) {
            mutableLiveData3.observe(fragment, new C507640Jol(new ALambdaS903S0100000_19(this, 427)));
        }
        C787530Uo8 c787530Uo86 = this.E;
        if (c787530Uo86 != null && (mutableLiveData2 = c787530Uo86.g) != null) {
            mutableLiveData2.observe(fragment, new C507640Jol(new ALambdaS907S0100000_23(this, 227)));
        }
        C787530Uo8 c787530Uo87 = this.E;
        if (c787530Uo87 != null && (mutableLiveData = c787530Uo87.h) != null) {
            mutableLiveData.observe(fragment, new C507640Jol(new ALambdaS903S0100000_19(this, 428)));
        }
    }
}
