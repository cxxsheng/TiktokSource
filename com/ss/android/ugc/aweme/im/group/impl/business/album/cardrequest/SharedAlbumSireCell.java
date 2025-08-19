package com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest;

import X.AbstractC576280McB;
import X.C0MZJ;
import X.C0MZL;
import X.C1702080uHj;
import X.C1750190vXK;
import X.C1752090vaO;
import X.C552560Lf1;
import X.C556850Llw;
import X.C556930Lm4;
import X.C558580Loj;
import X.C558590Lok;
import X.C558920LpH;
import X.C817760Vvn;
import X.InterfaceC576170Mc0;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes6.dex */
public final class SharedAlbumSireCell extends AbstractC576280McB {
    public C0MZJ i;
    public SmartImageView j;
    public RefContent k;
    public C556930Lm4 l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f10603m;
    public DmtTextView n;

    public final void LJIJJ() {
        String mediaId;
        FrameLayout frameLayout = this.f10603m;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            ViewExtensionsKt.LJIIIIZZ(dmtTextView);
        }
        DmtTextView dmtTextView2 = this.n;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f114aa3));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharedAlbumSireCell setDeleted media_id: ");
        RefContent refContent = this.k;
        if (refContent != null) {
            mediaId = refContent.getMediaId();
        } else {
            mediaId = null;
        }
        sb.append(mediaId);
        C556850Llw.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        SmartImageView smartImageView;
        FrameLayout frameLayout;
        SmartImageView smartImageView2;
        GenericDraweeHierarchy hierarchy;
        super.LJFF();
        View view = this.d;
        DmtTextView dmtTextView = null;
        if (view != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        } else {
            smartImageView = null;
        }
        this.j = smartImageView;
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nbj);
        }
        View view3 = this.d;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qo2);
        } else {
            frameLayout = null;
        }
        this.f10603m = frameLayout;
        View view4 = this.d;
        if (view4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fvg);
        }
        this.n = dmtTextView;
        View view5 = this.d;
        if (view5 != null) {
            this.i = new C0MZJ(view5);
        }
        if (ABIMExperienceOptPart1.LJFF() && (smartImageView2 = this.j) != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(ABIMExperienceOptPart1.LJIIL()));
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        Message currentMsg;
        RefContent refContent;
        String mediaId;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null && (refContent = this.k) != null && (mediaId = refContent.getMediaId()) != null && !C552560Lf1.LIZ.LIZ(mediaId)) {
            C556930Lm4 c556930Lm4 = this.l;
            if (c556930Lm4 != null && c556930Lm4.LJIIJ()) {
                return;
            }
            MainCoroutineDispatcher context = Dispatchers.getMain();
            Intrinsics.checkNotNullParameter(context, "context");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(context), null, null, new SharedAlbumSireCell$singleClick$1(currentMsg, mediaId, this, null), 3, null);
        }
    }

    @Override // X.AbstractC576280McB
    public final String LJ(Message message) {
        BaseContent refMsgContent;
        Intrinsics.checkNotNullParameter(message, "message");
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint != null && (refMsgContent = refMsgHint.getRefMsgContent()) != null && refMsgContent.getType() == 8309) {
            if (CollectServiceImpl.LIZ.LJII(message.getConversationId())) {
                return C817760Vvn.LJFF(R.string.__res_0x7f1140c6);
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f114aa5);
        }
        if (CollectServiceImpl.LIZ.LJII(message.getConversationId())) {
            return C817760Vvn.LJFF(R.string.__res_0x7f1140c5);
        }
        return C817760Vvn.LJFF(R.string.__res_0x7f114aa4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumSireCell(int i, ViewGroup parentView) {
        super(parentView, i, R.layout.__res_0x7f0d1c66);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        RefContent refContent;
        String mediaId;
        C556930Lm4 sharedAlbumMediaStruct;
        boolean z;
        boolean z2;
        C1752090vaO c1752090vaOLJIIIZ;
        C558590Lok c558590LokLIZLLL;
        boolean z3;
        C558590Lok c558590LokLJI;
        String strLJFF;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        UrlModel urlModelLIZIZ = null;
        CharSequence text = null;
        urlModelLIZIZ = null;
        urlModelLIZIZ = null;
        urlModelLIZIZ = null;
        if (refMsgContent instanceof RefContent) {
            refContent = (RefContent) refMsgContent;
        } else {
            refContent = null;
        }
        this.k = refContent;
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            ViewExtensionsKt.makeGone(dmtTextView);
        }
        RefContent refContent2 = this.k;
        if (refContent2 != null) {
            mediaId = refContent2.getMediaId();
        } else {
            mediaId = null;
        }
        String mediaId2 = String.valueOf(mediaId);
        C552560Lf1 c552560Lf1 = C552560Lf1.LIZ;
        synchronized (c552560Lf1) {
            Intrinsics.checkNotNullParameter(mediaId2, "mediaId");
            long jCurrentTimeMillis = System.currentTimeMillis();
            IMKevaConfig.Companion.getClass();
            sharedAlbumMediaStruct = C1750190vXK.LIZ().getSharedAlbumMediaStruct(mediaId2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SharedAlbumMediaCardManager getMedia mediaId: ");
            sb.append(mediaId2);
            sb.append("  value: ");
            if (sharedAlbumMediaStruct != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
        }
        this.l = sharedAlbumMediaStruct;
        if (c552560Lf1.LIZ(mediaId2)) {
            LJIJJ();
            return;
        }
        C556930Lm4 c556930Lm4 = this.l;
        if (c556930Lm4 != null && c556930Lm4.LJIIJ()) {
            C556930Lm4 c556930Lm42 = this.l;
            if (c556930Lm42 == null) {
                return;
            }
            FrameLayout frameLayout = this.f10603m;
            if (frameLayout != null) {
                ViewExtensionsKt.makeGone(frameLayout);
            }
            DmtTextView dmtTextView2 = this.n;
            if (dmtTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.n;
            if (dmtTextView3 != null) {
                if (c556930Lm42.LJIIJJI()) {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aa8);
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aab);
                }
                dmtTextView3.setText(strLJFF);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SharedAlbumSireCell setInvalidUI media_id:");
            sb2.append(c556930Lm42.LJ());
            sb2.append(' ');
            DmtTextView dmtTextView4 = this.n;
            if (dmtTextView4 != null) {
                text = dmtTextView4.getText();
            }
            sb2.append((Object) text);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb2));
            return;
        }
        C556930Lm4 c556930Lm43 = this.l;
        if (c556930Lm43 == null) {
            return;
        }
        DmtTextView dmtTextView5 = this.n;
        if (dmtTextView5 != null) {
            ViewExtensionsKt.makeGone(dmtTextView5);
        }
        FrameLayout frameLayout2 = this.f10603m;
        if (frameLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout2);
        }
        if (c556930Lm43.LJIIJJI() && (c558590LokLJI = c556930Lm43.LJI()) != null && c558590LokLJI.LJIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c556930Lm43.LJIIJJI()) {
            C558590Lok c558590LokLJI2 = c556930Lm43.LJI();
            if (c558590LokLJI2 != null) {
                urlModelLIZIZ = C558580Loj.LIZIZ(c558590LokLJI2);
            }
        } else if (c556930Lm43.LJIIL() && (c1752090vaOLJIIIZ = c556930Lm43.LJIIIZ()) != null && (c558590LokLIZLLL = c1752090vaOLJIIIZ.LIZLLL()) != null) {
            urlModelLIZIZ = C558580Loj.LIZIZ(c558590LokLIZLLL);
        }
        RefContent refContent3 = this.k;
        if (refContent3 != null && !refContent3.isSharedAlbumRefVideoContent()) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0MZL c0mzl = new C0MZL(urlModelLIZIZ, null, z3, z2, null, 66);
        int i = C558920LpH.LIZ;
        Pair<Integer, Integer> pairLJFF = MediaViewSizeHelper.LJFF(refMsgHint);
        C0MZJ c0mzj = this.i;
        if (c0mzj == null) {
            return;
        }
        c0mzj.LIZ(c0mzl, pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue(), "SharedAlbumSireCell", false, null, null, null, null);
    }
}
