package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore;

import X.AbstractC1838680xq3;
import X.AbstractC1841990xvO;
import X.AbstractC559790Lqg;
import X.C0LUG;
import X.C0LUI;
import X.C0LUN;
import X.C0M3W;
import X.C0MQ7;
import X.C0MQC;
import X.C0MQE;
import X.C0MQR;
import X.C0MR9;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C1839320xr5;
import X.C1839400xrD;
import X.C1839840xrv;
import X.C1839930xs4;
import X.C1839940xs5;
import X.C1840330xsi;
import X.C1840600xt9;
import X.C1840770xtQ;
import X.C1840800xtT;
import X.C1841050xts;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841370xuO;
import X.C1841420xuT;
import X.C1841540xuf;
import X.C1841560xuh;
import X.C1841570xui;
import X.C1841630xuo;
import X.C1841640xup;
import X.C1841660xur;
import X.C1841670xus;
import X.C1841690xuu;
import X.C1841710xuw;
import X.C1841740xuz;
import X.C1841750xv0;
import X.C1841760xv1;
import X.C1841790xv4;
import X.C1843070xx8;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C2304011F0i;
import X.C559780Lqf;
import X.C559810Lqi;
import X.C559880Lqp;
import X.C572400MQh;
import X.C572480MQp;
import X.C577190Mde;
import X.C580010MiC;
import X.InterfaceC1752370vaq;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838950xqU;
import X.InterfaceC1840010xsC;
import X.InterfaceC1840020xsD;
import X.InterfaceC1840970xtk;
import X.InterfaceC1841320xuJ;
import Y.ACallableS423S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.ConversationPageDataSource;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.FilterScope;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectNightModeColorFix;
import com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell.ShareButtonCellRender;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.head.ShareFeedMoreHeadRender;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.RecentShareListPlaceRender;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class ShareFeedMorePickerLauncher extends C1841170xu4 {
    public final MutableLiveData<List<IMContact>> A;
    public final MutableLiveData<Boolean> B;
    public final Context d;
    public final SharePackage e;
    public final IImShareCallback f;
    public final String g;
    public final String h;
    public final Callback<RelationPanelData> i;
    public final String j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f10831m;
    public final EnterRelationParams.GroupTypeFilter n;
    public final LinkedHashSet<IMContact> o;
    public final boolean p;
    public final boolean q;
    public final ChatEnterParams r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1840010xsC f10832t;
    public final boolean u;
    public final boolean v;
    public AbstractC1838680xq3 w;
    public C0MR9 x;
    public C1840600xt9 y;
    public C1840330xsi z;

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return null;
    }

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        int i = ABTestSelectPanelUIRefactor.LIZ;
        if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
            return new InterfaceC1841320xuJ() { // from class: X.0xu0
                @Override // X.InterfaceC1841320xuJ
                public final InterfaceC1101400eet LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final InterfaceC1841800xv5 LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final C0MQ5 LJ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final void LJII(InterfaceC1838040xp1 pickerContext) {
                    Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                @Override // X.InterfaceC1841320xuJ
                public final void LJFF(List<C1842120xvb> selectedDataList) {
                    ?? EmptyList;
                    InterfaceC555920LkR interfaceC555920LkRLIZ;
                    List<C1842120xvb> listLIZ;
                    Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                    IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ShareFeedMorePickerLauncher ");
                    sb.append(C1748690vUu.LIZIZ(selectedDataList));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    ShareFeedMorePickerLauncher shareFeedMorePickerLauncher = this.LIZ;
                    InterfaceC1838040xp1 interfaceC1838040xp1 = shareFeedMorePickerLauncher.b;
                    if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
                        EmptyList = new ArrayList();
                        Iterator it = listLIZ.iterator();
                        while (it.hasNext()) {
                            Object obj = ((C1842120xvb) it.next()).LIZJ;
                            if ((obj instanceof IMContact) && obj != null) {
                                EmptyList.add(obj);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.PICKER;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateSelected updateSelectedData cellsize = ");
                    sb2.append(EmptyList.size());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    shareFeedMorePickerLauncher.B.postValue(Boolean.valueOf(C1748690vUu.LIZIZ(EmptyList)));
                    shareFeedMorePickerLauncher.A.postValue(CollectionsKt___CollectionsKt.toList((Iterable) EmptyList));
                }
            };
        }
        return null;
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        C1840600xt9 c1840600xt9LJJI = LJJI();
        return new ShareFeedMoreHeadRender(this.h, c1840600xt9LJJI, new ALambdaS509S0200000_36(c1840600xt9LJJI, this, 66));
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        C0MR9 shareButtonCellRender;
        if (this.x == null) {
            int i = ABTestSelectPanelUIRefactor.LIZ;
            if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
                shareButtonCellRender = new C1839940xs5(this.e, Boolean.valueOf(this.v), ABTestSelectPanelUIRefactor.LIZIZ(!this.v));
            } else {
                shareButtonCellRender = new ShareButtonCellRender(this.e, this.f, this.h, this.f10832t);
            }
            this.x = shareButtonCellRender;
        }
        C0MR9 c0mr9 = this.x;
        Intrinsics.checkNotNull(c0mr9);
        return c0mr9;
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZ = new ALambdaS950S0100000_13(this, 68);
        c1841790xv4.LIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZ = new ALambdaS950S0100000_13(this, 69);
        c1841790xv4.LIZIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page", "ShareFeedMorePickerLauncher"), TuplesKt.to("enter_from", this.g), TuplesKt.to("enter_method", this.h));
    }

    public final int LJJIFFI() {
        if ((C1839400xrD.LIZ & 4) != 0) {
            return (int) (C1843070xx8.LJII * UIUtils.getScreenHeight(this.d));
        }
        int i = ABTestSelectPanelUIRefactor.LIZ;
        if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
            return C1841540xuf.LIZIZ;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 568, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C1841170xu4
    public final C1841750xv0 LJIIIZ() {
        boolean z;
        int i = ABTestSelectPanelUIRefactor.LIZ;
        if (!ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
            return null;
        }
        if (this.z == null) {
            boolean z2 = this.v;
            SharePackage sharePackage = this.e;
            IImShareCallback iImShareCallback = this.f;
            InterfaceC1840010xsC interfaceC1840010xsC = this.f10832t;
            boolean z3 = this.u;
            if (this.r != null) {
                z = true;
            } else {
                z = false;
            }
            this.z = new C1840330xsi(z2, sharePackage, iImShareCallback, interfaceC1840010xsC, z3, z, this.A, this.B);
        }
        C1841750xv0 c1841750xv0 = new C1841750xv0();
        C1840330xsi c1840330xsi = this.z;
        Intrinsics.checkNotNull(c1840330xsi);
        c1841750xv0.LIZ = CollectionsKt__CollectionsJVMKt.listOf(c1840330xsi);
        c1841750xv0.LIZIZ = true;
        return c1841750xv0;
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        boolean z;
        boolean z2 = !this.s;
        Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(this.e);
        boolean searchAutoFocus = false;
        if (awemeExtractAwemeFromSharePackage != null && awemeExtractAwemeFromSharePackage.isNormalVideo()) {
            z = true;
        } else {
            z = false;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0LUN(new C559780Lqf(z2, true ^ z), new C0LUI(FilterScope.PAGE, AFLambdaS394S0000000_36.get$arr$(137)), LJJ(""), 20));
        C1841710xuw c1841710xuw = new C1841710xuw(false, 4);
        ChatEnterParams chatEnterParams = this.r;
        if (chatEnterParams != null) {
            searchAutoFocus = chatEnterParams.getSearchAutoFocus();
        }
        return new C1843580xxx(null, null, "搜索", false, c1841710xuw, null, listListOf, searchAutoFocus, 5495);
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        Drawable drawable;
        int i = ABTestSelectPanelUIRefactor.LIZ;
        ABTestSelectPanelUIRefactor.LIZIZ(!this.v);
        int iLJJIFFI = LJJIFFI();
        C1841570xui c1841570xui = new C1841570xui(null, null, 15);
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            if (ContactSelectNightModeColorFix.LIZ()) {
                drawable = ContextCompat.getDrawable(this.d, R.drawable.im_bg_contact_select_fragment_radius_20);
            } else {
                drawable = ContextCompat.getDrawable(this.d, R.drawable.im_bg_contact_select_fragment_radius_20);
            }
            c1841570xui.LIZ = drawable;
        }
        return new C1841250xuC(null, Integer.valueOf(iLJJIFFI), c1841570xui, null, 823);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1840600xt9 LJJI() {
        /*
            r4 = this;
            X.0xt9 r0 = r4.y
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = r4.s
            if (r0 != 0) goto L7c
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0xp5 r0 = r0.getSecurityCompliance()
            boolean r0 = r0.isTeenModeON()
            if (r0 != 0) goto L7c
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper r0 = com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper.LIZ()
            if (r0 != 0) goto L7c
            int r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZ
            boolean r0 = r4.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZIZ(r0)
            if (r0 == 0) goto L7c
            boolean r0 = r4.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZJ(r0)
            if (r0 != 0) goto L55
            X.0xt9 r3 = new X.0xt9
            X.0xtf r2 = new X.0xtf
            r2.<init>()
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838778(0x7f11473a, float:1.9310789E38)
            java.lang.String r1 = r1.getString(r0)
            r0 = 2131246201(0x7f083c79, float:1.81089E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.<init>(r2, r1, r0)
        L52:
            r4.y = r3
            return r3
        L55:
            boolean r0 = r4.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZLLL(r0)
            if (r0 == 0) goto L7c
            X.0xt9 r3 = new X.0xt9
            X.0xtg r2 = new X.0xtg
            r2.<init>()
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838779(0x7f11473b, float:1.931079E38)
            java.lang.String r1 = r1.getString(r0)
            r0 = 2131246140(0x7f083c3c, float:1.8108776E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.<init>(r2, r1, r0)
            goto L52
        L7c:
            r3 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher.LJJI():X.0xt9");
    }

    @Override // X.C1841170xu4
    public final void onCreate() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        super.onCreate();
        String string = null;
        IMLog2.LJIIJ(IMModuleTag.PICKER, "ShareFeedMorePickerLauncher onCreate", null);
        EventBusWrapper.register(this);
        EventBusWrapper.post(new C1841050xts());
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            C2304011F0i.LIZ(dialog, "a1128.b865042", 1, this.e, "ContactSelectFragment");
            C2304011F0i.LIZ(dialog, "a1128.b865042", 2, this.e, "ContactSelectFragment");
        }
        InterfaceC1840010xsC interfaceC1840010xsC = this.f10832t;
        if (interfaceC1840010xsC != null) {
            interfaceC1840010xsC.onDialogShow();
        }
        SharePackage sharePackage = this.e;
        if (sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                string = extras.getString("expect_mob_event_name");
            }
            if (!Intrinsics.areEqual(string, "share_live")) {
                ImTask.callInBackground("ShareFeedMorePicker_logShare", new ACallableS423S0100000_36(this, 15));
            }
        }
    }

    @Override // X.C1841170xu4
    public final C1841760xv1 LJIIL() {
        String string;
        boolean z;
        Bundle extras;
        ArrayList arrayList = new ArrayList();
        int i = ABTestSelectPanelUIRefactor.LIZ;
        if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
            SharePackage sharePackage = this.e;
            C1840800xtT c1840800xtT = new C1840800xtT();
            InterfaceC1840970xtk interfaceC1840970xtk = new InterfaceC1840970xtk() { // from class: X.0xt0
                @Override // X.InterfaceC1840970xtk
                public final boolean LIZ(C1034390cuo panelEventBeforeInterceptor) {
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    if (Intrinsics.areEqual(panelEventBeforeInterceptor.LIZIZ, Boolean.TRUE)) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        List<IMContact> list = panelEventBeforeInterceptor.LIZJ;
                        if (list != null) {
                            linkedHashSet.addAll(list);
                        }
                        if (linkedHashSet.size() + 1 > SelectionPanelMaxSelectCountSettings.LIZ()) {
                            DuxToast.showText(this.LIZ.d, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, Integer.valueOf(SelectionPanelMaxSelectCountSettings.LIZ())));
                            return true;
                        }
                    }
                    return false;
                }
            };
            C1840770xtQ c1840770xtQ = new C1840770xtQ();
            c1840770xtQ.LIZ = c1840800xtT.LIZ;
            c1840770xtQ.LIZIZ = interfaceC1840970xtk;
            c1840770xtQ.LIZJ = c1840800xtT.LIZIZ;
            arrayList.add(new RecentShareListPlaceRender(sharePackage, c1840770xtQ, this.A, new ALambdaS950S0100000_13(this, 67)));
        }
        if (!this.s && !PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            ContactSelectHelper.LIZ.getClass();
            if (!ContactSelectHelper.LIZ()) {
                ALambdaS973S0100000_36 aLambdaS973S0100000_36 = new ALambdaS973S0100000_36(this, 33);
                LJJI();
                InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
                SharePackage sharePackage2 = this.e;
                if (sharePackage2 == null || (extras = sharePackage2.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
                    string = this.g;
                }
                String strLJ = C1839930xs4.LJ(this.e, !this.v);
                if (strLJ == null) {
                    strLJ = this.h;
                }
                ChatEnterParams chatEnterParams = this.r;
                String str = this.j;
                boolean z2 = this.v;
                SharePackage sharePackage3 = this.e;
                IImShareCallback iImShareCallback = this.f;
                if (LJJI() == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.w = interfaceC1838950xqUCreate.LIZLLL(string, strLJ, aLambdaS973S0100000_36, chatEnterParams, str, z2, sharePackage3, iImShareCallback, z, Integer.valueOf(LJJIFFI()));
            }
        }
        AbstractC1838680xq3 abstractC1838680xq3 = this.w;
        if (abstractC1838680xq3 != null) {
            arrayList.add(abstractC1838680xq3);
        }
        if (C1748690vUu.LIZIZ(arrayList)) {
            C1841760xv1 c1841760xv1 = new C1841760xv1();
            c1841760xv1.LIZ = arrayList;
            return c1841760xv1;
        }
        return null;
    }

    @Override // X.C1841170xu4
    public final void onDestroy() {
        List<IMContact> arrayList;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        super.onDestroy();
        IMLog2.LJIIJ(IMModuleTag.PICKER, "ShareFeedMorePickerLauncher onDestroy", null);
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.b;
        int i = 3;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            C2304011F0i.LIZ(dialog, "a1128.b865042", 3, this.e, "ContactSelectFragment");
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object obj = this.x;
        if (obj instanceof InterfaceC1840020xsD) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell.ShareCellRecord");
            arrayList = ((InterfaceC1840020xsD) obj).LIZJ();
            for (IMContact iMContact : arrayList) {
                if (iMContact instanceof IMConversation) {
                    String conversationId = ((IMConversation) iMContact).getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList2.add(conversationId);
                } else if (iMContact instanceof IMUser) {
                    String secUid = iMContact.getSecUid();
                    if (secUid == null) {
                        secUid = "";
                    }
                    arrayList3.add(secUid);
                }
            }
        } else {
            arrayList = new ArrayList<>();
        }
        Callback<RelationPanelData> callback = this.i;
        if (callback != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            if ((!arrayList2.isEmpty()) || (!arrayList3.isEmpty())) {
                i = 1;
            }
            relationPanelData.setShareStatus(i);
            if (relationPanelData.getShareStatus() == 1) {
                relationPanelData.getExtra().putStringArray("group_ids", (String[]) arrayList2.toArray(new String[0]));
                relationPanelData.getExtra().putStringArray("sec_ids", (String[]) arrayList3.toArray(new String[0]));
                int i2 = ABTestSelectPanelUIRefactor.LIZ;
                if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
                    relationPanelData.getExtra().putSerializable("selected_contact", CollectionsKt___CollectionsKt.toHashSet(arrayList));
                    relationPanelData.getExtra().putSerializable("btn_clicked_contact", CollectionsKt___CollectionsKt.toHashSet(new ArrayList()));
                } else {
                    relationPanelData.getExtra().putSerializable("selected_contact", CollectionsKt___CollectionsKt.toHashSet(new ArrayList()));
                    relationPanelData.getExtra().putSerializable("btn_clicked_contact", CollectionsKt___CollectionsKt.toHashSet(arrayList));
                }
            }
            callback.run(relationPanelData);
        }
        InterfaceC1840010xsC interfaceC1840010xsC = this.f10832t;
        if (interfaceC1840010xsC != null) {
            interfaceC1840010xsC.onDialogDismiss();
        }
        EventBusWrapper.post(new C1839840xrv());
        EventBusWrapper.post(new C1841050xts());
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        boolean z;
        String string;
        String itemType;
        C1841370xuO c1841370xuO;
        final List listEmptyList;
        List listSplit$default;
        final Set set;
        Bundle extras;
        List mutableList;
        ContactSelectHelper.LIZ.getClass();
        RelationFilterParams relationFilterParams = ContactSelectHelper.LIZIZ;
        if (!this.s && !PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() && !ContactSelectHelper.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = this.k;
        boolean z3 = this.l;
        List<String> list = this.f10831m;
        EnterRelationParams.GroupTypeFilter groupTypeFilter = this.n;
        SharePackage sharePackage = this.e;
        boolean z4 = this.s;
        int i = ABTestSelectPanelUIRefactor.LIZ;
        ABTestSelectPanelUIRefactor.LIZIZ(!this.v);
        ABTestSelectPanelUIRefactor.LIZJ(!this.v);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (relationFilterParams.LIZIZ) {
            linkedHashSet.add(C1841640xup.LIZIZ);
            linkedHashSet.add(C1841660xur.LIZIZ);
        }
        if (relationFilterParams.LJIJJ) {
            linkedHashSet.add(C1841640xup.LIZIZ);
        }
        if (relationFilterParams.LJIL) {
            linkedHashSet.add(C1841630xuo.LIZIZ);
        }
        if (relationFilterParams.LJIJJLI) {
            linkedHashSet.add(C559880Lqp.LIZIZ);
        }
        if (relationFilterParams.LIZJ) {
            linkedHashSet.add(C1841660xur.LIZIZ);
        }
        if (relationFilterParams.LJI) {
            linkedHashSet.add(C1841670xus.LIZIZ);
        }
        if (C1748690vUu.LIZIZ(relationFilterParams.LJIILIIL)) {
            C559810Lqi c559810Lqi = new C559810Lqi();
            c559810Lqi.LIZ = relationFilterParams.LJIILIIL;
            linkedHashSet.add(c559810Lqi);
        }
        Map<String, String> map = relationFilterParams.LJIILJJIL;
        if (map != null && !map.isEmpty()) {
            C0M3W c0m3w = new C0M3W();
            c0m3w.LIZ = relationFilterParams.LJIILJJIL;
            linkedHashSet.add(c0m3w);
        }
        if (relationFilterParams.LJJI) {
            linkedHashSet.add(C1841560xuh.LIZIZ);
        }
        if (relationFilterParams.LJJIFFI) {
            linkedHashSet.add(C1841740xuz.LIZIZ);
        }
        if (relationFilterParams.LJJ) {
            linkedHashSet.add(C577190Mde.LIZIZ);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShare().isSharePanelFlowFollowRecent()) {
            InterfaceC1752370vaq flowBiz = platformAbility.getFlowBiz();
            Aweme aweme = relationFilterParams.LJJIJ;
            String str = relationFilterParams.LJJIJIIJI;
            if (str == null) {
                str = "";
            }
            if (!flowBiz.LJ(aweme, str)) {
                linkedHashSet.add(C1841690xuu.LIZIZ);
            }
        }
        linkedHashSet.add(C580010MiC.LIZIZ);
        if (z) {
            linkedHashSet.add(C1841640xup.LIZIZ);
        }
        if (z2) {
            linkedHashSet.add(C1841660xur.LIZIZ);
        }
        if (z3) {
            linkedHashSet.add(C1841560xuh.LIZIZ);
        }
        List listListOf = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (C1748690vUu.LIZIZ(list)) {
            C559810Lqi c559810Lqi2 = new C559810Lqi();
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            c559810Lqi2.LIZ = mutableList;
            linkedHashSet.add(c559810Lqi2);
        }
        if (groupTypeFilter != null) {
            final ShareFeedMorePickerLauncher$getFilerSet$2 shareFeedMorePickerLauncher$getFilerSet$2 = new ShareFeedMorePickerLauncher$getFilerSet$2(groupTypeFilter);
            final ShareFeedMorePickerLauncher$getFilerSet$3 shareFeedMorePickerLauncher$getFilerSet$3 = new ShareFeedMorePickerLauncher$getFilerSet$3(groupTypeFilter);
            final int i2 = 3;
            final Object[] objArr4 = objArr3 == true ? 1 : 0;
            linkedHashSet.add(new AbstractC559790Lqg(objArr4, shareFeedMorePickerLauncher$getFilerSet$2, shareFeedMorePickerLauncher$getFilerSet$3, i2) { // from class: X.0Lql
                public final Set<String> LIZIZ;
                public final Set<String> LIZJ;
                public final Function1<String, Boolean> LIZLLL;
                public final Function1<String, Boolean> LJ;

                @Override // X.AbstractC559790Lqg
                public final boolean LJ(IMContact item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (item instanceof IMConversation) {
                        IMConversation iMConversation = (IMConversation) item;
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                        String strValueOf = String.valueOf(iMConversation.getGroupType());
                        Set<String> set2 = this.LIZIZ;
                        if (set2 != null && set2.contains(strValueOf)) {
                            return false;
                        }
                        Function1<String, Boolean> function1 = this.LIZLLL;
                        if (function1 != null && !function1.invoke(strValueOf).booleanValue()) {
                            return false;
                        }
                        String strLJJJIL = ConversationExtKt.LJJJIL(conversationLJII);
                        Set<String> set3 = this.LIZJ;
                        if (set3 != null && set3.contains(strLJJJIL)) {
                            return false;
                        }
                        Function1<String, Boolean> function12 = this.LJ;
                        if (function12 != null && !function12.invoke(strLJJJIL).booleanValue()) {
                            return false;
                        }
                    }
                    return true;
                }

                {
                    set = (i2 & 1) != 0 ? null : objArr4;
                    function1 = (i2 & 4) != 0 ? null : shareFeedMorePickerLauncher$getFilerSet$2;
                    function1 = (i2 & 8) != 0 ? null : shareFeedMorePickerLauncher$getFilerSet$3;
                    this.LIZIZ = set;
                    this.LIZJ = null;
                    this.LIZLLL = function1;
                    this.LJ = function1;
                }
            });
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("exclude_group_type");
        } else {
            string = null;
        }
        if (C1748690vUu.LIZ(string)) {
            if (string != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                set = CollectionsKt___CollectionsKt.toSet(listSplit$default);
            } else {
                set = null;
            }
            final int i3 = 14;
            final Object[] objArr5 = objArr2 == true ? 1 : 0;
            final Object[] objArr6 = objArr == true ? 1 : 0;
            linkedHashSet.add(new AbstractC559790Lqg(set, objArr5, objArr6, i3) { // from class: X.0Lql
                public final Set<String> LIZIZ;
                public final Set<String> LIZJ;
                public final Function1<String, Boolean> LIZLLL;
                public final Function1<String, Boolean> LJ;

                @Override // X.AbstractC559790Lqg
                public final boolean LJ(IMContact item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (item instanceof IMConversation) {
                        IMConversation iMConversation = (IMConversation) item;
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                        String strValueOf = String.valueOf(iMConversation.getGroupType());
                        Set<String> set2 = this.LIZIZ;
                        if (set2 != null && set2.contains(strValueOf)) {
                            return false;
                        }
                        Function1<String, Boolean> function1 = this.LIZLLL;
                        if (function1 != null && !function1.invoke(strValueOf).booleanValue()) {
                            return false;
                        }
                        String strLJJJIL = ConversationExtKt.LJJJIL(conversationLJII);
                        Set<String> set3 = this.LIZJ;
                        if (set3 != null && set3.contains(strLJJJIL)) {
                            return false;
                        }
                        Function1<String, Boolean> function12 = this.LJ;
                        if (function12 != null && !function12.invoke(strLJJJIL).booleanValue()) {
                            return false;
                        }
                    }
                    return true;
                }

                {
                    set = (i3 & 1) != 0 ? null : set;
                    function1 = (i3 & 4) != 0 ? null : objArr5;
                    function1 = (i3 & 8) != 0 ? null : objArr6;
                    this.LIZIZ = set;
                    this.LIZJ = null;
                    this.LIZLLL = function1;
                    this.LJ = function1;
                }
            });
        }
        if (z4) {
            linkedHashSet.add(C1841640xup.LIZIZ);
        }
        linkedHashSet.add(new C0LUI(FilterScope.PAGE, AFLambdaS394S0000000_36.get$arr$(136)));
        CombineFilter combineFilter = new CombineFilter(CollectionsKt___CollectionsKt.toList(linkedHashSet));
        ArrayList arrayList = new ArrayList();
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        if (Intrinsics.areEqual(itemType, "aweme") && platformAbility.getShare().isAwemeSharePackage(sharePackage)) {
            Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage);
            InterfaceC1752370vaq flowBiz2 = platformAbility.getFlowBiz();
            String string2 = sharePackage.getExtras().getString("enter_from");
            if (string2 == null) {
                string2 = "";
            }
            if (flowBiz2.LJ(awemeExtractAwemeFromSharePackage, string2)) {
                arrayList.add(new C0LUG(new DoubaoDataSource(), null, null, LJJ(ShareFeedMoreHeadRender.Companion.ShareHeadEnum.RECENT.getHeadId()), 1, 1, 70));
            }
        }
        ConversationPageDataSource conversationPageDataSource = new ConversationPageDataSource();
        if (IMSharePanelMuteGroupSortExp.LIZIZ()) {
            c1841370xuO = new C1841370xuO();
        } else {
            c1841370xuO = null;
        }
        arrayList.add(new C0LUG(conversationPageDataSource, combineFilter, c1841370xuO, LJJ(ShareFeedMoreHeadRender.Companion.ShareHeadEnum.RECENT.getHeadId()), LivePhotoEditExperiments.DEFAULT, LivePhotoEditExperiments.DEFAULT, 64));
        final int i4 = 0;
        arrayList.add(new C0LUG(new AbstractC1841990xvO(i4) { // from class: X.0y0Z
            @Override // X.AbstractC1841990xvO
            public final List<ContactFollowCondition> LJI() {
                return C381270EqQ.LIZIZ();
            }

            @Override // X.AbstractC1841990xvO
            public final String LJII() {
                String strLJIIJJI = C194974119t.LJIIJJI();
                Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getFollowSql(...)");
                return strLJIIJJI;
            }

            {
                super(null, true);
            }
        }, combineFilter, new C1841420xuT(), LJJ(ShareFeedMoreHeadRender.Companion.ShareHeadEnum.FOLLOW.getHeadId()), 30000, 30000, 64));
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("更多分享", arrayList, null, null, 12));
        if (ABTestSelectPanelUIRefactor.LIZIZ(!this.v)) {
            LinkedHashSet<IMContact> linkedHashSet2 = this.o;
            if (linkedHashSet2 == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(linkedHashSet2)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0MQ7(new C0MQC<IMContact>(listEmptyList) { // from class: X.0MQG
                public final List<IMContact> LIZ;

                @Override // X.C0MQC
                public final void onInit() {
                }

                @Override // X.C0MQC
                public final void onRelease() {
                }

                @Override // X.C0MQC
                public final C0LUA LIZ() {
                    return new C0LUA(this.LIZ, false, -1L, null);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(listEmptyList, "injectList");
                    this.LIZ = listEmptyList;
                }
            }, LJJ("")));
        }
        return new C0MQE(listListOf2, listListOf, 10);
    }

    @Subscribe
    public final void onEvent(C1839320xr5 event) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null) {
            interfaceC1838030xp0LIZIZ.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1842060xvV LJJ(java.lang.String r8) {
        /*
            r7 = this;
            X.0xvV r1 = new X.0xvV
            r2 = 1
            boolean r0 = r7.q
            if (r0 != 0) goto L4a
            int r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZ
            boolean r0 = r7.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZIZ(r0)
            if (r0 != 0) goto L4a
            r3 = 0
        L14:
            int r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZ
            boolean r0 = r7.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZIZ(r0)
            r6 = 0
            if (r0 != 0) goto L42
            r4 = r6
        L22:
            boolean r0 = r7.v
            r0 = r0 ^ 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZIZ(r0)
            if (r0 == 0) goto L3f
            r5 = 0
        L2d:
            if (r8 == 0) goto L3b
            int r0 = r8.length()
            if (r0 == 0) goto L3b
            kotlin.jvm.internal.ALambdaS87S1000000_36 r6 = new kotlin.jvm.internal.ALambdaS87S1000000_36
            r0 = 2
            r6.<init>(r8, r0)
        L3b:
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L3f:
            boolean r5 = r7.p
            goto L2d
        L42:
            kotlin.jvm.internal.ALambdaS1021S0100000_36 r4 = new kotlin.jvm.internal.ALambdaS1021S0100000_36
            r0 = 8
            r4.<init>(r7, r0)
            goto L22
        L4a:
            r3 = 1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher.LJJ(java.lang.String):X.0xvV");
    }

    public ShareFeedMorePickerLauncher(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback<RelationPanelData> callback, String str3, boolean z, boolean z2, List<String> list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet<IMContact> linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
        this.e = sharePackage;
        this.f = iImShareCallback;
        this.g = str;
        this.h = str2;
        this.i = callback;
        this.j = str3;
        this.k = z;
        this.l = z2;
        this.f10831m = list;
        this.n = groupTypeFilter;
        this.o = linkedHashSet;
        this.p = z3;
        this.q = z4;
        this.r = chatEnterParams;
        this.s = z5;
        this.f10832t = interfaceC1840010xsC;
        this.u = z6;
        this.v = z7;
        this.A = new MutableLiveData<>(CollectionsKt__CollectionsKt.emptyList());
        this.B = new MutableLiveData<>(Boolean.FALSE);
    }
}
