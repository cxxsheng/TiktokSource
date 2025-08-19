package com.ss.android.ugc.aweme.im.sdk.comment;

import X.AbstractC1069060doj;
import X.C09B3;
import X.C1065070diI;
import X.C1069070dok;
import X.C1069510dpS;
import X.C1081810e9I;
import X.C1081910e9S;
import X.C15NY;
import X.C1744080vNT;
import X.C1748520vUd;
import X.C1841960xvL;
import X.C1846190y2A;
import X.C1849310y7C;
import X.C1855070yGU;
import X.C20553215Nv;
import X.C20647315k4;
import X.C514920K1f;
import X.C773930UHk;
import X.C962650b36;
import X.C970203k1;
import X.InterfaceC1066580dkj;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS16S0400000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS315S0100000_24;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.dux.image.DuxImageView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.CommonListUserChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentSharePanelHorSharePanelViewHolder implements InterfaceC1066580dkj {
    public int LIZ;
    public IUserActiveViewModel LIZIZ;
    public CommonListUserChatViewModel LIZJ;
    public TextView LIZLLL;
    public ImageView LJ;
    public ImageView LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public LinearLayout LJIIIIZZ;
    public TextView LJIIIZ;
    public DuxImageView LJIIJ;
    public CircleImageView LJIIJJI;
    public IMContact LJIIL;
    public InterfaceC1861020yQ5 LJIILIIL;
    public ViewGroup LJIILJJIL;
    public LinearLayout LJIILL;
    public SpannableStringBuilder LJIIZILJ;
    public boolean LJIJ;
    public ShareStatus LJIILLIIL = ShareStatus.SEND_STATE;
    public final boolean LJIJI = true;
    public final C1081810e9I LJIJJ = new InterfaceC1082350eAA() { // from class: X.0e9I
        @Override // X.InterfaceC1082350eAA
        public final void LIZ(int i, String str) {
            String strLIZIZ;
            IMContact iMContact = this.LIZ.LJIIL;
            if (iMContact != null) {
                strLIZIZ = C1841960xvL.LIZIZ(iMContact);
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, str)) {
                CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = this.LIZ;
                commentSharePanelHorSharePanelViewHolder.LJII(commentSharePanelHorSharePanelViewHolder.LJIIZILJ, i, commentSharePanelHorSharePanelViewHolder.LJIJ, commentSharePanelHorSharePanelViewHolder.LJIJJLI);
            }
        }
    };
    public Function1<? super Integer, Unit> LJIJJLI = AFLambdaS365S0000000_12.get$arr$(406);
    public final AObjectS162S0100000_24 LJIL = new AObjectS162S0100000_24(this, 81);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ShareStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareStatus[] $VALUES;
        public static final ShareStatus SEND_MSG_STATE;
        public static final ShareStatus SEND_STATE;

        public static EnumEntries<ShareStatus> getEntries() {
            return $ENTRIES;
        }

        public static ShareStatus[] values() {
            return (ShareStatus[]) $VALUES.clone();
        }

        static {
            ShareStatus shareStatus = new ShareStatus("SEND_STATE", 0);
            SEND_STATE = shareStatus;
            ShareStatus shareStatus2 = new ShareStatus("SEND_MSG_STATE", 1);
            SEND_MSG_STATE = shareStatus2;
            ShareStatus[] shareStatusArr = {shareStatus, shareStatus2};
            $VALUES = shareStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareStatusArr);
        }

        public static ShareStatus valueOf(String str) {
            return (ShareStatus) Enum.valueOf(ShareStatus.class, str);
        }

        public ShareStatus(String str, int i) {
        }
    }

    @Override // X.InterfaceC1066580dkj
    public final void onUnBind() {
        C09B3<Integer> c09b3Xu;
        IUserActiveViewModel iUserActiveViewModel = this.LIZIZ;
        if (iUserActiveViewModel != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.removeObserver(this.LJIL);
        }
    }

    public static boolean LJ(CommentLongPressImModel commentLongPressImModel, C1069070dok c1069070dok) {
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.contains(commentLongPressImModel.f10671m);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final void LJI(CommentLongPressImModel commentLongPressImModel, C1069070dok c1069070dok) {
        View parent;
        View view;
        View view2 = null;
        Object parent2 = null;
        if (LJ(commentLongPressImModel, c1069070dok)) {
            CircleImageView circleImageView = this.LJIIJJI;
            if (circleImageView != null) {
                circleImageView.setAlpha(0.5f);
            }
            DuxImageView duxImageView = this.LJIIJ;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.LJIIJ;
            if (duxImageView2 != null) {
                parent2 = duxImageView2.getParent();
            }
            if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        CircleImageView circleImageView2 = this.LJIIJJI;
        if (circleImageView2 != null) {
            circleImageView2.setAlpha(1.0f);
        }
        DuxImageView duxImageView3 = this.LJIIJ;
        if (duxImageView3 != null) {
            parent = duxImageView3.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            view2 = parent;
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DuxImageView duxImageView4 = this.LJIIJ;
        if (duxImageView4 != null) {
            duxImageView4.setVisibility(8);
        }
        Intrinsics.checkNotNull(this.LIZLLL);
        TextView textView = this.LJIIIZ;
        Intrinsics.checkNotNull(textView);
        ImageView imageView = this.LJII;
        Intrinsics.checkNotNull(imageView);
        LJIIIIZZ(textView, imageView, commentLongPressImModel.f10671m);
    }

    public final void LJFF(Function1<? super Integer, Unit> function1, boolean z) throws Resources.NotFoundException {
        String strLIZIZ;
        IMContact iMContact = this.LJIIL;
        if (iMContact != null) {
            strLIZIZ = C1841960xvL.LIZIZ(iMContact);
        } else {
            strLIZIZ = null;
        }
        LJII(this.LJIIZILJ, 0, z, function1);
        if (strLIZIZ != null) {
            if (this.LJIILIIL == null) {
                this.LJIILIIL = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            ViewGroup viewGroup = this.LJIILJJIL;
            if (viewGroup != null) {
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setIconWidth(11);
                c1849310y7C.LIZ.setIconHeight(14);
                c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewGroup.getResources(), R.color.__res_0x7f0610f3));
                c1849310y7C.LIZ.setAdaptLargeFontMode(true);
                c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewGroup.getResources(), R.color.__res_0x7f0610f3));
                c1849310y7C.LIZ.setOnlyWhiteBg(true);
                c1849310y7C.LIZ.setIcon2TextMargin(2);
                c1849310y7C.LIZ.setTextSizeDp(11);
                C15NY c15ny = new C15NY((View) viewGroup, strLIZIZ, "more_share", false, c1849310y7C.LIZ, (WeakReference<InterfaceC1082350eAA>) new WeakReference(this.LJIJJ));
                InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.LJIILIIL;
                if (interfaceC1861020yQ5 != null) {
                    interfaceC1861020yQ5.setViewVisibility(0);
                }
                viewGroup.setVisibility(0);
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.LJIILIIL;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.LIZ(c15ny);
                }
            }
        }
    }

    @Override // X.InterfaceC1066580dkj
    public final CommentSharePackage LIZIZ(CommentLongPressImModel commentLongPressImModel, View view, Map map) {
        return C1069510dpS.LIZLLL(commentLongPressImModel, view, map);
    }

    public final void LIZLLL(ShareStatus shareStatus, CommentLongPressImModel commentLongPressImModel, View view) {
        Object parent;
        Object parent2;
        int i = C773930UHk.LIZ[shareStatus.ordinal()];
        Object parent3 = null;
        if (i != 1) {
            if (i == 2) {
                TextView textView = this.LIZLLL;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.LJII;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = this.LJ;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                TextView textView2 = this.LJIIIZ;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ViewGroup viewGroup = this.LJIILJJIL;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ImageView imageView3 = this.LJI;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ImageView imageView4 = this.LJI;
                if (imageView4 != null) {
                    parent2 = imageView4.getParent();
                } else {
                    parent2 = null;
                }
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                ((View) parent2).setVisibility(8);
                LinearLayout linearLayout = this.LJIIIIZZ;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                ImageView imageView5 = this.LJFF;
                if (imageView5 != null) {
                    parent3 = imageView5.getParent();
                }
                View view2 = (View) parent3;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                ImageView imageView6 = this.LJFF;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
            }
        } else {
            ImageView imageView7 = this.LJFF;
            if (imageView7 != null) {
                parent = imageView7.getParent();
            } else {
                parent = null;
            }
            View view3 = (View) parent;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            ImageView imageView8 = this.LJFF;
            if (imageView8 != null) {
                imageView8.setVisibility(8);
            }
            TextView textView3 = this.LIZLLL;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.LJIIIZ;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.LJIILIIL;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            LinearLayout linearLayout2 = this.LJIIIIZZ;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            ImageView imageView9 = this.LJ;
            if (imageView9 != null) {
                imageView9.setVisibility(8);
            }
            Intrinsics.checkNotNull(this.LIZLLL);
            TextView textView5 = this.LJIIIZ;
            Intrinsics.checkNotNull(textView5);
            ImageView imageView10 = this.LJII;
            Intrinsics.checkNotNull(imageView10);
            LJIIIIZZ(textView5, imageView10, commentLongPressImModel.f10671m);
            ImageView imageView11 = this.LJII;
            if (imageView11 != null) {
                imageView11.setVisibility(8);
            }
            ImageView imageView12 = this.LJ;
            if (imageView12 != null) {
                imageView12.setVisibility(8);
            }
            ImageView imageView13 = this.LJI;
            if (imageView13 != null) {
                imageView13.setVisibility(0);
            }
            ImageView imageView14 = this.LJI;
            if (imageView14 != null) {
                parent3 = imageView14.getParent();
            }
            View view4 = (View) parent3;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            Drawable drawableTintDrawable = DrawableDslKt.tintDrawable(-1, ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f082aac));
            ImageView imageView15 = this.LJI;
            if (imageView15 != null) {
                imageView15.setImageDrawable(drawableTintDrawable);
            }
        }
        this.LJIILLIIL = shareStatus;
    }

    public final void LJIIIIZZ(TextView textView, ImageView imageView, IMContact iMContact) {
        String toastContent;
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        if (c1855070yGU.LIZJ().LJIIL(C1846190y2A.LIZ) && (c1855070yGU.LIZJ().LJII(iMContact) || c1855070yGU.LIZJ().LJIIJ(iMContact))) {
            this.LJIIZILJ = c1855070yGU.ui().LJFF(iMContact);
            if (iMContact instanceof IMUser) {
                ((IMUser) iMContact).setIncentiveChat(true);
            } else if (iMContact instanceof IMConversation) {
                ((IMConversation) iMContact).setIncentiveChat(true);
            }
        }
        if (iMContact instanceof IMUser) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            String secUid = iMContact.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(secUid);
            if (lLJIIJ != null && lLJIIJ.longValue() > 0) {
                Pair<Boolean, String> pairLJJIFFI = UserActiveStatusManager.LJJIFFI(lLJIIJ.longValue());
                if (pairLJJIFFI.getFirst().booleanValue()) {
                    this.LJIJ = true;
                    imageView.setVisibility(0);
                } else {
                    this.LJIJ = false;
                    imageView.setVisibility(8);
                }
                String second = pairLJJIFFI.getSecond();
                if (second != null && second.length() != 0) {
                    textView.setText(pairLJJIFFI.getSecond());
                    textView.setVisibility(0);
                    this.LJIJJLI.invoke(1);
                } else {
                    textView.setVisibility(8);
                    this.LJIJJLI.invoke(1);
                }
                if (this.LJIJI) {
                    LJFF(this.LJIJJLI, this.LJIJ);
                    return;
                }
                return;
            }
            this.LJIJ = false;
            textView.setVisibility(8);
            this.LJIJJLI.invoke(1);
            if (this.LJIJI) {
                LJFF(this.LJIJJLI, false);
            }
            imageView.setVisibility(8);
            return;
        }
        if (!(iMContact instanceof IMConversation)) {
            return;
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.LONG_PRESS_PULL, ((IMConversation) iMContact).getConversationId());
        if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (groupActiveInfoLJIIIZ != null && (toastContent = groupActiveInfoLJIIIZ.getToastContent()) != null && toastContent.length() != 0) {
            textView.setVisibility(0);
            textView.setText(toastContent);
            this.LJIJJLI.invoke(1);
        } else {
            textView.setVisibility(8);
            this.LJIJJLI.invoke(1);
        }
        if (!this.LJIJI) {
            return;
        }
        LJFF(this.LJIJJLI, this.LJIJ);
    }

    @Override // X.InterfaceC1066580dkj
    public final void LIZJ(CommentLongPressImModel qModelComment, View view, C1069070dok model) throws Throwable {
        CommonListUserChatViewModel commonListUserChatViewModelLJIIIIZZ;
        Object parent;
        Object parent2;
        IUserActiveViewModel userViewModel;
        ShareStatus shareStatus;
        Object parent3;
        Object parent4;
        View view2;
        View view3;
        Object parent5;
        Object parent6;
        Object parent7;
        Object parent8;
        View view4;
        View view5;
        View view6;
        View view7;
        ImageView imageView;
        C09B3<Integer> c09b3Xu;
        DialogFragment dialogFragment;
        DialogFragment dialogFragment2;
        DialogFragment dialogFragment3;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Integer numValueOf;
        DialogFragment dialogFragment4;
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZ == 0) {
            this.LIZ = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706c2);
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        if (contactService != null) {
            AbstractC1069060doj abstractC1069060doj = model.l;
            if (abstractC1069060doj != null) {
                dialogFragment4 = abstractC1069060doj.LIZLLL;
            } else {
                dialogFragment4 = null;
            }
            commonListUserChatViewModelLJIIIIZZ = contactService.LJIIIIZZ(dialogFragment4);
        } else {
            commonListUserChatViewModelLJIIIIZZ = null;
        }
        if (!(commonListUserChatViewModelLJIIIIZZ instanceof CommonListUserChatViewModel)) {
            commonListUserChatViewModelLJIIIIZZ = null;
        }
        this.LIZJ = commonListUserChatViewModelLJIIIIZZ;
        if (qModelComment.f10671m instanceof FakeMoreIMContact) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d18f0, (ViewGroup) view, true);
            final ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dml);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bqe);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
            if (imageView2 != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            Boolean boolLIZIZ = ImSharePanelMoreBtnExp.LIZ().LIZIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(R.drawable.__res_0x7f08108c);
            }
            IMProxy.get().getShareService().LLFZ(imageView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), numValueOf);
            if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZJ(), bool) && textView != null) {
                textView.setText(ImSharePanelMoreBtnExp.LIZ().LIZ());
            }
            float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
            if (bigFontScale == 1.15f) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, false);
                }
                if (imageView2 != null) {
                    C20647315k4.LIZLLL(imageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                if (textView != null) {
                    C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                }
            } else if (bigFontScale == 1.3f) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, false);
                }
                if (imageView2 != null) {
                    C20647315k4.LIZLLL(imageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                if (textView != null) {
                    C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                }
            }
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0400000_24(model, this, qModelComment, view, 12));
                TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.0e9G
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView3 = imageView2;
                        IMProxy.get().getShareService().LJIIL().LIZ(2, new C1081910e9S(null, new C970203k1(imageView3, CollectionsKt__CollectionsJVMKt.listOf(imageView3)), null, null, 13), AFLambdaS322S0000000_24.get$arr$(515), null, null);
                    }
                });
            }
        } else {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d18f1, viewGroup, true);
            this.LJIIJJI = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_iv);
            this.LJIILL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bqe);
            this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj);
            this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si5);
            this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vo);
            this.LJIILJJIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_m);
            this.LJFF = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dhv);
            this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lb2);
            this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vk);
            this.LJIIIIZZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xtd);
            this.LJIIL = qModelComment.f10671m;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xtb);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xtc);
            this.LJIIJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_i_res_0x7f0a4cbf);
            this.LJIJJLI = new AObjectS315S0100000_24(this, 1);
            ImageView imageView3 = this.LJI;
            if (imageView3 != null) {
                parent = imageView3.getParent();
            } else {
                parent = null;
            }
            View view8 = (View) parent;
            if (view8 != null) {
                float f = 16;
                view8.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                view8.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ImageView imageView4 = this.LJI;
            if (imageView4 != null) {
                parent2 = imageView4.getParent();
            } else {
                parent2 = null;
            }
            View view9 = (View) parent2;
            if (view9 != null) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f060156));
                gradientDrawable.setSize(iRoundToInt, iRoundToInt);
                gradientDrawable.setShape(1);
                gradientDrawable.setStroke(UnitUtils.dp2px(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f060167));
                view9.setBackground(gradientDrawable);
            }
            C1069510dpS.LIZ(this.LJIIJJI, qModelComment);
            C1069510dpS.LIZIZ(this.LIZLLL, qModelComment);
            Intrinsics.checkNotNull(this.LIZLLL);
            TextView textView2 = this.LJIIIZ;
            Intrinsics.checkNotNull(textView2);
            ImageView imageView5 = this.LJII;
            Intrinsics.checkNotNull(imageView5);
            LJIIIIZZ(textView2, imageView5, qModelComment.f10671m);
            IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
            if (userActiveStatusService != null) {
                AbstractC1069060doj abstractC1069060doj2 = model.l;
                if (abstractC1069060doj2 != null) {
                    dialogFragment2 = abstractC1069060doj2.LIZLLL;
                } else {
                    dialogFragment2 = null;
                }
                userViewModel = userActiveStatusService.getUserViewModel(dialogFragment2, UserActiveFetchScene.LONG_PRESS_PULL);
            } else {
                userViewModel = null;
            }
            this.LIZIZ = userViewModel;
            if (userViewModel != null && (c09b3Xu = userViewModel.xu()) != null) {
                AbstractC1069060doj abstractC1069060doj3 = model.l;
                if (abstractC1069060doj3 != null) {
                    dialogFragment = abstractC1069060doj3.LIZLLL;
                } else {
                    dialogFragment = null;
                }
                Intrinsics.checkNotNull(dialogFragment, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                c09b3Xu.observe(dialogFragment, this.LJIL);
            }
            C1744080vNT.LIZJ(view, C1748520vUd.LIZLLL(qModelComment.f10671m));
            if (((Set) qModelComment.p.getValue()).contains(qModelComment.f10671m)) {
                shareStatus = ShareStatus.SEND_MSG_STATE;
            } else {
                shareStatus = ShareStatus.SEND_STATE;
            }
            LIZLLL(shareStatus, qModelComment, view);
            if (this.LJIILLIIL == ShareStatus.SEND_MSG_STATE && (imageView = this.LJII) != null) {
                imageView.setVisibility(8);
            }
            if (C962650b36.LIZ()) {
                ImageView imageView6 = this.LJII;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
                ImageView imageView7 = this.LJI;
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
                ImageView imageView8 = this.LJI;
                if (imageView8 != null) {
                    parent5 = imageView8.getParent();
                } else {
                    parent5 = null;
                }
                if ((parent5 instanceof View) && (view7 = (View) parent5) != null) {
                    view7.setVisibility(8);
                }
                ImageView imageView9 = this.LJFF;
                if (imageView9 != null) {
                    imageView9.setVisibility(8);
                }
                ImageView imageView10 = this.LJFF;
                if (imageView10 != null) {
                    parent6 = imageView10.getParent();
                } else {
                    parent6 = null;
                }
                if ((parent6 instanceof ViewGroup) && (view6 = (View) parent6) != null) {
                    view6.setVisibility(8);
                }
                Drawable drawableTintDrawable = DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewGroup.getContext().getResources(), R.color.white), ResourcesCompat.getDrawable(viewGroup.getContext().getResources(), R.drawable.__res_0x7f082b9a, null));
                DuxImageView duxImageView = this.LJIIJ;
                if (duxImageView != null) {
                    duxImageView.setImageDrawable(drawableTintDrawable);
                }
                DuxImageView duxImageView2 = this.LJIIJ;
                if (duxImageView2 != null) {
                    parent7 = duxImageView2.getParent();
                } else {
                    parent7 = null;
                }
                if ((parent7 instanceof ViewGroup) && (view5 = (View) parent7) != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    Resources resources = viewGroup.getContext().getResources();
                    if (resources != null) {
                        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06103a));
                    }
                    gradientDrawable2.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
                    gradientDrawable2.setShape(1);
                    view5.setBackground(gradientDrawable2);
                }
                DuxImageView duxImageView3 = this.LJIIJ;
                if (duxImageView3 != null) {
                    C20647315k4.LIZLLL(duxImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                DuxImageView duxImageView4 = this.LJIIJ;
                if (duxImageView4 != null) {
                    parent8 = duxImageView4.getParent();
                } else {
                    parent8 = null;
                }
                if ((parent8 instanceof ViewGroup) && (view4 = (View) parent8) != null) {
                    C20647315k4.LIZLLL(view4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                LJI(qModelComment, model);
            }
            ImageView imageView11 = this.LJI;
            if (imageView11 != null) {
                imageView11.setVisibility(8);
            }
            ImageView imageView12 = this.LJI;
            if (imageView12 != null) {
                parent3 = imageView12.getParent();
            } else {
                parent3 = null;
            }
            if ((parent3 instanceof View) && (view3 = (View) parent3) != null) {
                view3.setVisibility(8);
            }
            ImageView imageView13 = this.LJ;
            if (imageView13 != null) {
                imageView13.setVisibility(8);
            }
            ImageView imageView14 = this.LJII;
            if (imageView14 != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
                gradientDrawable3.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
                gradientDrawable3.setShape(1);
                imageView14.setBackground(gradientDrawable3);
            }
            ImageView imageView15 = this.LJII;
            if (imageView15 != null) {
                C20647315k4.LIZLLL(imageView15, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
            }
            Intrinsics.checkNotNull(this.LIZLLL);
            TextView textView3 = this.LJIIIZ;
            Intrinsics.checkNotNull(textView3);
            ImageView imageView16 = this.LJII;
            Intrinsics.checkNotNull(imageView16);
            LJIIIIZZ(textView3, imageView16, qModelComment.f10671m);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0400000_24(model, this, qModelComment, view, 13));
            CircleImageView circleImageView = this.LJIIJJI;
            if (circleImageView != null) {
                IMProxy.get().getShareService().LJIIL().LIZ(2, new C1081910e9S(this.LJIIL, new C970203k1(view, CollectionsKt__CollectionsJVMKt.listOf(circleImageView)), null, "CommentSharePanelHorSharePanelViewHolder", 4), new ALambdaS850S0100000_19(model, 503), new ALambdaS497S0200000_24(qModelComment, model, 114), new ALambdaS600S0200000_24(this, model, 6));
            }
            float bigFontScale2 = PlatformAbility.LIZIZ.getShare().getBigFontScale();
            if (bigFontScale2 == 1.15f) {
                TextView textView4 = this.LIZLLL;
                if (textView4 != null) {
                    C20647315k4.LIZJ(textView4, Float.valueOf(14.0f));
                }
                TextView textView5 = this.LJIIIZ;
                if (textView5 != null) {
                    C20647315k4.LIZJ(textView5, Float.valueOf(12.0f));
                }
                LinearLayout linearLayout = this.LJIILL;
                if (linearLayout != null) {
                    C20647315k4.LIZLLL(linearLayout, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                CircleImageView circleImageView2 = this.LJIIJJI;
                if (circleImageView2 != null) {
                    C20647315k4.LIZLLL(circleImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            } else if (bigFontScale2 == 1.3f) {
                TextView textView6 = this.LIZLLL;
                if (textView6 != null) {
                    C20647315k4.LIZJ(textView6, Float.valueOf(15.0f));
                }
                TextView textView7 = this.LJIIIZ;
                if (textView7 != null) {
                    C20647315k4.LIZJ(textView7, Float.valueOf(13.0f));
                }
                LinearLayout linearLayout2 = this.LJIILL;
                if (linearLayout2 != null) {
                    C20647315k4.LIZLLL(linearLayout2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 119, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                CircleImageView circleImageView3 = this.LJIIJJI;
                if (circleImageView3 != null) {
                    C20647315k4.LIZLLL(circleImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                DuxImageView duxImageView5 = this.LJIIJ;
                if (duxImageView5 != null) {
                    C20647315k4.LIZLLL(duxImageView5, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                DuxImageView duxImageView6 = this.LJIIJ;
                if (duxImageView6 != null) {
                    parent4 = duxImageView6.getParent();
                } else {
                    parent4 = null;
                }
                if (parent4 instanceof ViewGroup) {
                    view2 = (View) parent4;
                } else {
                    view2 = null;
                }
                if (view2 != null) {
                    C20647315k4.LIZLLL(view2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                ImageView imageView17 = this.LJII;
                if (imageView17 != null) {
                    C20647315k4.LIZLLL(imageView17, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            }
        }
        AbstractC1069060doj abstractC1069060doj4 = model.l;
        if (abstractC1069060doj4 != null && (dialogFragment3 = abstractC1069060doj4.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(model, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.a) != null) {
            mutableLiveData.observe(dialogFragment3, new C514920K1f(new ALambdaS247S0300000_24(this, qModelComment, model, 43)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.text.SpannableStringBuilder r14, int r15, boolean r16, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r17) {
        /*
            r13 = this;
            r6 = r14
            if (r6 != 0) goto L6
            if (r15 != 0) goto L6
            return
        L6:
            r12 = 0
            r2 = 1
            if (r6 == 0) goto L45
            if (r15 == 0) goto L17
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r0 = " "
            r1.<init>(r0)
            android.text.SpannableStringBuilder r6 = r1.append(r6)
        L17:
            android.widget.TextView r0 = r13.LJIIIZ
            if (r0 == 0) goto L1e
            r0.setVisibility(r12)
        L1e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = r17
            r1.invoke(r0)
            android.widget.TextView r0 = r13.LJIIIZ
            if (r0 == 0) goto L2e
            r0.setText(r6)
        L2e:
            com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder$ShareStatus r1 = r13.LJIILLIIL
            com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder$ShareStatus r0 = com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder.ShareStatus.SEND_MSG_STATE
            if (r1 != r0) goto L44
            android.widget.TextView r0 = r13.LJIIIZ
            r1 = 8
            if (r0 == 0) goto L3d
            r0.setVisibility(r1)
        L3d:
            X.0yQ5 r0 = r13.LJIILIIL
            if (r0 == 0) goto L44
            r0.setViewVisibility(r1)
        L44:
            return
        L45:
            if (r16 == 0) goto L98
            android.text.SpannableStringBuilder r6 = new android.text.SpannableStringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            android.widget.TextView r0 = r13.LJIIIZ
            r7 = 0
            if (r0 == 0) goto L71
            java.lang.CharSequence r0 = r0.getText()
        L5b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.<init>(r0)
            android.widget.TextView r0 = r13.LJIIIZ
            if (r0 == 0) goto L6d
            android.text.TextPaint r7 = r0.getPaint()
        L6d:
            int r8 = r13.LIZ
            int r8 = r8 - r15
            goto L73
        L71:
            r0 = r7
            goto L5b
        L73:
            android.text.StaticLayout r5 = new android.text.StaticLayout     // Catch: java.lang.Exception -> L84
            android.text.Layout$Alignment r9 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.Exception -> L84
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L84
            int r0 = r5.getLineCount()     // Catch: java.lang.Exception -> L84
            if (r0 != r2) goto L98
            goto L17
        L84:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.com4.com204"
            java.lang.String r0 = "gtelin1cou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.String r1 = "calculateTextWidth error"
            r0 = 14
            X.C559630LqQ.LJFF(r1, r12, r12, r12, r0)
            goto L17
        L98:
            java.lang.String r6 = ""
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder.LJII(android.text.SpannableStringBuilder, int, boolean, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC1066580dkj
    public final void LIZ(Comment comment, CommentRoot commentRoot, IMContact iMContact, String str, String str2, Map map) {
        C1069510dpS.LJ(commentRoot, iMContact, comment, str, map, str2);
    }
}
