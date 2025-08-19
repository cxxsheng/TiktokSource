package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C098S;
import X.C0XNL;
import X.C15NY;
import X.C1708180uRZ;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1754620veT;
import X.C1839400xrD;
import X.C1839580xrV;
import X.C1839590xrW;
import X.C1840880xtb;
import X.C1843660xy5;
import X.C1849310y7C;
import X.C1858640yMF;
import X.C194978119x;
import X.C20553215Nv;
import X.C398590FdG;
import X.C962630b34;
import X.InterfaceC1861020yQ5;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.IncentiveAvatarDecorView;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ContactSelectBaseViewHolder extends RecyclerView.ViewHolder {
    public Function4<? super Integer, ? super Integer, ? super View, ? super Function0<Unit>, Unit> A;
    public UrlModel B;
    public boolean C;
    public final ListParams a;
    public final ContactSelectListViewModel b;
    public final Set<IPanelEventListener> c;
    public final boolean d;
    public final ContactSelectFragmentAdapter e;
    public final ImImageView f;
    public final ImImageView g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final AvatarImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f10820m;
    public final ImageView n;
    public final DmtTextView o;
    public InterfaceC1861020yQ5 p;
    public final SimpleDraweeView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final IncentiveAvatarDecorView f10821t;
    public final View u;
    public final ViewStub v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public IMContact z;

    public void m2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public void t2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void o2(IMContact contact) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Function2<? super IMContact, ? super String, String> function2 = this.a.LJIILLIIL;
        if (function2 != null) {
            strInvoke = function2.invoke(contact, "");
        } else {
            strInvoke = null;
        }
        j2(strInvoke);
    }

    public void q2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        s2(Boolean.valueOf(p2(item)));
    }

    public final void j2(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.s;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(charSequence);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.s;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setVisibility(8);
    }

    public boolean p2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<IMContact> listMl1 = this.b.ml1();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMl1, 10));
        Iterator it = ((ArrayList) listMl1).iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getSingleId());
        }
        return arrayList.contains(item.getSingleId());
    }

    public final void r2(IMConversation con) {
        Intrinsics.checkNotNullParameter(con, "con");
        String str = this.b.e;
        if (StringExtKt.isNotNullOrEmpty(str) && con.getExtra("search_hint_uid") == null) {
            String string = null;
            if (1 != 0 && str != null) {
                DmtTextView dmtTextView = this.l;
                CharSequence text = dmtTextView.getText();
                if (text != null) {
                    string = text.toString();
                }
                dmtTextView.setText(SearchUtils.LJIIIIZZ(string, 0, str, UserPublishActiveness.INVALID_VALUE, 0, 96));
            }
        }
    }

    public void k2(IMConversation con) {
        Intrinsics.checkNotNullParameter(con, "con");
        boolean zOl1 = this.b.ol1();
        String str = this.b.e;
        if (zOl1) {
            if (C962630b34.LIZLLL) {
                r2(con);
                return;
            }
            String conversationName = con.getConversationName();
            String strLJ = C194978119x.LJ(conversationName);
            Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strLJFF = C194978119x.LJFF(conversationName);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = strLJFF.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String strLIZIZ = C194978119x.LIZIZ(conversationName, lowerCase, lowerCase2, str);
            DmtTextView mNameTv = this.l;
            Intrinsics.checkNotNullExpressionValue(mNameTv, "mNameTv");
            if (conversationName == null) {
                conversationName = "";
            }
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C398590FdG.LJFF(mNameTv, conversationName, strLIZIZ, 0, true);
            return;
        }
        this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
    }

    public final void s2(Boolean bool) {
        ChooseMode chooseMode = this.a.LIZJ;
        boolean zBooleanValue = true;
        if (!Intrinsics.areEqual(chooseMode, C1840880xtb.LIZIZ) && !Intrinsics.areEqual(chooseMode, new ChooseMode() { // from class: X.0xtc
        })) {
            if (!Intrinsics.areEqual(chooseMode, C1839590xrW.LIZIZ) && !Intrinsics.areEqual(chooseMode, new ChooseMode() { // from class: X.0xtd
            })) {
                if (chooseMode instanceof ChooseMode.Button) {
                    ImImageView imImageView = this.g;
                    if (imImageView != null) {
                        imImageView.setVisibility(8);
                    }
                    ImImageView imImageView2 = this.f;
                    if (imImageView2 != null) {
                        imImageView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (chooseMode instanceof C1839580xrV) {
                    ImImageView imImageView3 = this.g;
                    if (imImageView3 != null) {
                        imImageView3.setVisibility(8);
                    }
                    ImImageView imImageView4 = this.f;
                    if (imImageView4 == null) {
                        return;
                    }
                    imImageView4.setVisibility(8);
                    return;
                }
                if (chooseMode instanceof C1843660xy5) {
                    ImImageView imImageView5 = this.g;
                    if (imImageView5 != null) {
                        imImageView5.setVisibility(8);
                    }
                    ImImageView imImageView6 = this.f;
                    if (imImageView6 == null) {
                        return;
                    }
                    imImageView6.setVisibility(8);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ImImageView imImageView7 = this.f;
            if (imImageView7 != null) {
                imImageView7.setVisibility(0);
            }
            ImImageView imImageView8 = this.g;
            if (imImageView8 != null) {
                imImageView8.setVisibility(8);
            }
            ImImageView imImageView9 = this.f;
            if (imImageView9 == null) {
                return;
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else if (C098S.LIZIZ(Boolean.valueOf(imImageView9.isSelected()))) {
                zBooleanValue = false;
            }
            imImageView9.setSelected(zBooleanValue);
            return;
        }
        ImImageView imImageView10 = this.g;
        if (imImageView10 != null) {
            imImageView10.setVisibility(0);
        }
        ImImageView imImageView11 = this.f;
        if (imImageView11 != null) {
            imImageView11.setVisibility(8);
        }
        ImImageView imImageView12 = this.g;
        if (imImageView12 == null) {
            return;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else if (C098S.LIZIZ(Boolean.valueOf(imImageView12.isSelected()))) {
            zBooleanValue = false;
        }
        imImageView12.setSelected(zBooleanValue);
    }

    public void l2(IMUser user, IMUser iMUser) {
        String str;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(user, "user");
        ContactSelectListViewModel contactSelectListViewModel = this.b;
        if (contactSelectListViewModel == null || (str = contactSelectListViewModel.e) == null) {
            str = "";
        }
        ContactParams contactParams = contactSelectListViewModel.k;
        String str2 = null;
        if (contactParams != null) {
            str2 = contactParams.LJIILJJIL;
        }
        if (C962630b34.LIZLLL && str.length() > 0) {
            Context context = this.l.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CharSequence charSequenceLIZ = C398590FdG.LIZ(72, context, user, null, str, str2, true);
            if (charSequenceLIZ != null) {
                this.l.setText(charSequenceLIZ);
                return;
            }
        }
        if (ConversationExtKt.LLJJJIL(user) && (strLIZIZ = C1708180uRZ.LIZIZ(user)) != null) {
            this.l.setText(strLIZIZ);
            return;
        }
        DmtTextView mNameTv = this.l;
        Intrinsics.checkNotNullExpressionValue(mNameTv, "mNameTv");
        C398590FdG.LJII(mNameTv, user, str, true, true, str2, Boolean.valueOf(this.a.LJJI), this.f10820m);
    }

    public final void i2(IMContact iMContact, String location) {
        String conversationId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.p;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        if (iMContact instanceof IMUser) {
            conversationId = C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        } else if (!(iMContact instanceof IMConversation)) {
            return;
        } else {
            conversationId = ((IMConversation) iMContact).getConversationId();
        }
        if (conversationId != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) != null) {
            if (this.p == null) {
                this.p = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            StreakUIConfigParams.Companion.getClass();
            C1849310y7C c1849310y7C = new C1849310y7C();
            c1849310y7C.LIZ.setIconWidth(14);
            c1849310y7C.LIZ.setIconHeight(18);
            c1849310y7C.LIZ.setIcon2TextMargin(2);
            c1849310y7C.LIZ.setTextSizeSp(14);
            c1849310y7C.LIZ.setRootViewLeftMargin(4);
            if (!this.a.LJJIII && !C1839400xrD.LIZIZ()) {
                z = false;
            } else {
                z = true;
            }
            c1849310y7C.LIZ.setAdaptLargeFontMode(z);
            c1849310y7C.LIZ.setStyleSuffix("_contact_select");
            C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, location, false, c1849310y7C.LIZ, 32);
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.p;
            if (interfaceC1861020yQ52 != null) {
                interfaceC1861020yQ52.setViewVisibility(0);
            }
            if (platformAbility.getAccount().LJI()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.p;
            if (interfaceC1861020yQ53 != null) {
                interfaceC1861020yQ53.LIZ(c15ny);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04b3  */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.im.service.model.IMContact r14, com.ss.android.ugc.aweme.im.service.model.IMContact r15, int r16) {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder.h2(com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.im.service.model.IMContact, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactSelectBaseViewHolder(final View view, ListParams listParams, ContactSelectListViewModel mMemberListViewModel, Set<? extends IPanelEventListener> panelEventListenerSet, boolean z, Fragment fragment, ContactSelectFragmentAdapter adapter) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listParams, "listParams");
        Intrinsics.checkNotNullParameter(mMemberListViewModel, "mMemberListViewModel");
        Intrinsics.checkNotNullParameter(panelEventListenerSet, "panelEventListenerSet");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = listParams;
        this.b = mMemberListViewModel;
        this.c = panelEventListenerSet;
        this.d = z;
        this.e = adapter;
        this.f = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dh8);
        this.g = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dh6);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nt0);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kzo);
        this.k = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
        this.f10820m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ryb);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_8_res_0x7f0ac488);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dfx);
        this.q = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.m61);
        this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lqb);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f0w);
        this.f10821t = (IncentiveAvatarDecorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lo4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.v = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4rd_res_0x7f0ac765);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 712));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(fragment, this, 141));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(fragment, this, 142));
        ChooseMode chooseMode = listParams.LIZJ;
        if (!(chooseMode instanceof ChooseMode.Button) && !(chooseMode instanceof C1843660xy5)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    String singleId;
                    ContactSelectBaseViewHolder contactSelectBaseViewHolder = ContactSelectBaseViewHolder.this;
                    List<String> list = contactSelectBaseViewHolder.b.u;
                    IMContact iMContact = contactSelectBaseViewHolder.z;
                    String simpleName = null;
                    if (iMContact != null) {
                        singleId = iMContact.getSingleId();
                    } else {
                        singleId = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(list, singleId)) {
                        if (C1748690vUu.LIZ(ContactSelectBaseViewHolder.this.b.w)) {
                            C1745020vOz.LJIIIIZZ(view.getContext(), ContactSelectBaseViewHolder.this.b.w, 0, 12);
                        }
                    } else {
                        Function4<? super Integer, ? super Integer, ? super View, ? super Function0<Unit>, Unit> function4 = ContactSelectBaseViewHolder.this.A;
                        if (function4 != null) {
                            Integer numValueOf = Integer.valueOf(ContactSelectBaseViewHolder.this.getAdapterPosition());
                            Intrinsics.checkNotNull(view2);
                            function4.invoke(2, numValueOf, view2, new ALambdaS867S0100000_36(ContactSelectBaseViewHolder.this, 711));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.ContactSelectBaseViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_ContactSelectBaseViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (listParams.LJJII && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }
}
