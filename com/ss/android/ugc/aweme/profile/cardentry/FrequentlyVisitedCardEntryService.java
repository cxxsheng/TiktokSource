package com.ss.android.ugc.aweme.profile.cardentry;

import X.C10K4;
import X.C19408410pj;
import X.C19411410qD;
import X.C2227308hI;
import X.C931360aEd;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.WatchHistoryUrlSetting;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CardEntryDiamondStruct;
import com.ss.android.ugc.aweme.profile.model.FrequentlyVisitedCardData;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FrequentlyVisitedCardEntryService implements InterfaceC19407610pb, InterfaceC19408910po {
    public static final Lazy<FrequentlyVisitedCardEntryService> e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(508));
    public IProfileCardEntryView a;
    public LinearLayout b;
    public DuxAvatar c;
    public DuxTextView d;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
    }

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        this.c = null;
        this.d = null;
        this.b = null;
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        iProfileCardEntryView.LIZJ(c19408410pj);
        this.a = iProfileCardEntryView;
        LJIIJJI(iProfileCardEntryView, c19408410pj);
    }

    @Override // X.InterfaceC19408910po
    public final void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
        String text;
        CardEntry cardEntry;
        CardEntryDiamondStruct cardEntryDiamondStruct;
        CardEntry cardEntry2;
        CardEntryDiamondStruct cardEntryDiamondStruct2;
        UrlModel iconStatic = null;
        if (c19408410pj != null && (cardEntry2 = c19408410pj.LIZLLL) != null && (cardEntryDiamondStruct2 = cardEntry2.diamondStruct) != null) {
            text = cardEntryDiamondStruct2.getText();
        } else {
            text = null;
        }
        c19411410qD.LIZIZ = text;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null && (cardEntryDiamondStruct = cardEntry.diamondStruct) != null) {
            iconStatic = cardEntryDiamondStruct.getIconStatic();
        }
        c19411410qD.LIZ = iconStatic;
    }

    public final void LJIIJJI(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        FrequentlyVisitedCardData frequentlyVisitedCardData;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (iProfileCardEntryView != null && c19408410pj.LIZLLL != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
            String str = c19408410pj.LIZLLL.cardData;
            UrlModel urlModelLIZ = null;
            if (str != null) {
                frequentlyVisitedCardData = (FrequentlyVisitedCardData) GsonProtectorUtils.fromJson(new Gson(), str, FrequentlyVisitedCardData.class);
            } else {
                frequentlyVisitedCardData = null;
            }
            String string = c19408410pj.LIZLLL.subtitle;
            if (string == null) {
                string = ResUtilKt.getString(R.string.__res_0x7f116f2a);
            } else {
                Intrinsics.checkNotNull(string);
            }
            DuxTextView duxTextView = this.d;
            if (duxTextView != null) {
                duxTextView.setText(string);
            }
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                layoutParams = duxTextView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (frequentlyVisitedCardData != null && frequentlyVisitedCardData.LIZ() != null) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(4);
                }
                DuxAvatar duxAvatar = this.c;
                if (duxAvatar != null) {
                    C931360aEd.LJ(duxAvatar);
                }
            } else {
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(0);
                }
                DuxAvatar duxAvatar2 = this.c;
                if (duxAvatar2 != null) {
                    C931360aEd.LIZJ(duxAvatar2);
                }
            }
            if (frequentlyVisitedCardData != null) {
                urlModelLIZ = frequentlyVisitedCardData.LIZ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ));
            lightenImageRequestBuilderLoad.callerId("FrequentlyVisitedCardEntryService");
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(99));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.10Pa
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        DuxAvatar duxAvatar3 = this.a.c;
                        if (duxAvatar3 != null) {
                            duxAvatar3.setAvatar(bitmap);
                        }
                        DuxAvatar duxAvatar4 = this.a.c;
                        if (duxAvatar4 != null) {
                            C931360aEd.LJ(duxAvatar4);
                        }
                        DuxTextView duxTextView3 = this.a.d;
                        ViewGroup.LayoutParams layoutParams2 = null;
                        if (duxTextView3 != null) {
                            layoutParams2 = duxTextView3.getLayoutParams();
                        }
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams2.leftMargin = DuxUnitExtensionKt.dp2px(4);
                            DuxTextView duxTextView4 = this.a.d;
                            if (duxTextView4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView4, marginLayoutParams2);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC19408910po
    public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        CardEntry cardEntry;
        if (iProfileCardEntryView == null) {
            return false;
        }
        if (c19408410pj != null && fragmentActivity != null && (cardEntry = c19408410pj.LIZLLL) != null && cardEntry.gotoUrl != null) {
            SmartRouter.buildRoute(iProfileCardEntryView.getContext(), c19408410pj.LIZLLL.gotoUrl).open();
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) WatchHistoryUrlSetting.LIZ.getValue());
        sb.append("&enter_from=personal_homepage&landing=visited");
        SmartRouter.buildRoute(iProfileCardEntryView.getContext(), StringBuilderCache.release(sb)).open();
        return true;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        this.a = iProfileCardEntryView;
        if (iProfileCardEntryView != null) {
            LinearLayout linearLayout = new LinearLayout(iProfileCardEntryView.getContext());
            this.b = linearLayout;
            linearLayout.setOrientation(0);
            this.c = new DuxAvatar(iProfileCardEntryView.getContext(), null, 14);
            ProfileLargeFontModeUtil.LIZ.getClass();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ProfileLargeFontModeUtil.LJIIJJI(16), ProfileLargeFontModeUtil.LJIIJJI(16));
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 != null) {
                linearLayout2.addView(this.c, layoutParams);
            }
            DuxAvatar duxAvatar = this.c;
            if (duxAvatar != null) {
                duxAvatar.setAvatarInset(0);
            }
            DuxAvatar duxAvatar2 = this.c;
            if (duxAvatar2 != null) {
                duxAvatar2.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(1));
            }
            DuxAvatar duxAvatar3 = this.c;
            if (duxAvatar3 != null) {
                C931360aEd.LIZJ(duxAvatar3);
            }
            layoutParams.gravity = 16;
            DuxTextView duxTextView = new DuxTextView(iProfileCardEntryView.getContext(), null, 0);
            this.d = duxTextView;
            duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIJJI(12));
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iProfileCardEntryView.getContext(), R.color.__res_0x7f060198));
            }
            DuxTextView duxTextView3 = this.d;
            if (duxTextView3 != null) {
                duxTextView3.setGravity(17);
            }
            DuxTextView duxTextView4 = this.d;
            if (duxTextView4 != null) {
                duxTextView4.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(1));
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 != null) {
                linearLayout3.addView(this.d, layoutParams2);
            }
            iProfileCardEntryView.setCustomSubTitleView(this.b);
        }
        LJIIJJI(iProfileCardEntryView, c19408410pj);
        return this;
    }
}
