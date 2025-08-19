package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.C0XNL;
import X.C1511405p7;
import X.C1736950vBy;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1849950y8E;
import X.C1850040y8N;
import X.C1850730y9U;
import X.C1850840y9f;
import X.C1851580yAr;
import X.C1853590yE6;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C579310Mh4;
import X.InterfaceC1849940y8D;
import Y.ACListenerS48S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.VirtualAvatarEntryViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuide;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VirtualAvatarEntryViewHolder extends C1850730y9U {
    public static final /* synthetic */ int n = 0;
    public boolean e;
    public final RemoteImageView f;
    public final ImageView g;
    public final ImageView h;
    public final TextView i;
    public final ImageView j;
    public final RemoteImageView k;
    public DmtDialog l;

    /* renamed from: m, reason: collision with root package name */
    public C1849950y8E<?> f10801m;

    @Override // X.C1850730y9U
    public final void bind() {
        h2(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualAvatarEntryViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = C1754050vdY.LJ().LIZ.getBoolean("show_virtual_entrance_dot", true);
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4u9_res_0x7f0ac800);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.k = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnj);
    }

    public final void h2(VirtualAvatarGuide virtualAvatarGuide) {
        String str;
        RemoteImageView remoteImageView;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VirtualAvatarEntryViewHolder bind, mInfo?.guideUrl is ");
        String str2 = null;
        if (virtualAvatarGuide != null) {
            str = virtualAvatarGuide.z;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        RemoteImageView remoteImageView2 = this.f;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(0);
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setText("抖音仔仔");
        }
        if (virtualAvatarGuide != null) {
            C1849950y8E<?> c1849950y8ELIZ = C1850040y8N.LIZ(virtualAvatarGuide, null, this.f10801m);
            this.f10801m = c1849950y8ELIZ;
            if (c1849950y8ELIZ != null) {
                c1849950y8ELIZ.LIZ(new InterfaceC1849940y8D() { // from class: X.0y7x
                    @Override // X.InterfaceC1849940y8D
                    public final AppCompatTextView LIZIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final View LIZLLL() {
                        return null;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final String getAweType() {
                        return "recommend";
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final RemoteImageView LIZJ() {
                        return this.LIZ.k;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final List<View> LJFF() {
                        ArrayList arrayList = new ArrayList();
                        VirtualAvatarEntryViewHolder virtualAvatarEntryViewHolder = this.LIZ;
                        ImageView imageView3 = virtualAvatarEntryViewHolder.h;
                        if (imageView3 != null) {
                            arrayList.add(imageView3);
                        }
                        ImageView imageView4 = virtualAvatarEntryViewHolder.j;
                        if (imageView4 != null) {
                            arrayList.add(imageView4);
                        }
                        return arrayList;
                    }
                });
            }
            str2 = virtualAvatarGuide.z;
        }
        if (!TextUtils.isEmpty(str2) && (remoteImageView = this.f) != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str2;
            frescoLoadParams.setAutoPlayAnimations(true);
            c555440Ljf.LIZ("cause_VirtualAvatarEntryViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_legacy_profile_loading);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        } else {
            RemoteImageView remoteImageView3 = this.f;
            if (remoteImageView3 != null) {
                remoteImageView3.setActualImageResource(R.drawable.im_legacy_profile_loading);
            }
        }
        if (this.e) {
            ImageView imageView3 = this.j;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.im_bg_im_online_list_cell_dot_hint);
            }
        } else {
            ImageView imageView4 = this.j;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            RemoteImageView remoteImageView4 = this.k;
            if (remoteImageView4 != null) {
                remoteImageView4.setVisibility(8);
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "business");
        c1849320y7D.LJJIFFI("awe_type", "avatar_guide");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(virtualAvatarGuide));
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
        C1511405p7.LIZIZ(this.itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.adapter.VirtualAvatarEntryViewHolder.bind.2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass2.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass2 anonymousClass2, View view) {
                int i;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",3,");
                        sb2.append(anonymousClass2.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.ada.VirtualAvatarEntryViewHolder$bind$2", "com_ss_android_ugc_aweme_im_sdk_relations_adapter_VirtualAvatarEntryViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                anonymousClass2.getClass();
                if (view.getContext() instanceof Activity) {
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("type", "avatar_guide");
                    C1866710yZG.LJFF("online_board_cell_long_press", c1849320y7D2.builder());
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    RecommendFriendsInfo recommendFriendsInfo = new RecommendFriendsInfo();
                    if (C1865790yXm.LJIILJJIL()) {
                        i = R.drawable.im_ic_close_friends_action_close_night;
                    } else {
                        i = R.drawable.im_ic_close_friends_action_close;
                    }
                    String string = view.getContext().getString(R.string.__res_0x7f114ce0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    new OnlineListLongPressPopupWindow(context2, CollectionsKt__CollectionsJVMKt.listOf(new C1853590yE6(recommendFriendsInfo, i, string, new ALambdaS509S0200000_36(VirtualAvatarEntryViewHolder.this, view, 60)))).LIZLLL(view);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS48S0200000_36(virtualAvatarGuide, this, 16));
    }
}
