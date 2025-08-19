package com.ss.android.ugc.aweme.im.sdk.group.ai.invite;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C2239311Cdy;
import X.InterfaceC2239331Ce0;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.invite.Bot;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupDuxTagsLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GroupInviteAiViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final AvatarImageView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final GroupDuxTagsLayout e;
    public final ImageView f;
    public final Lazy g;
    public Bot h;

    public final void h2() {
        C2239311Cdy c2239311Cdy = (C2239311Cdy) this.g.getValue();
        if (c2239311Cdy != null) {
            Bot bot = this.h;
            getAdapterPosition();
            if (bot != null) {
                List<String> value = c2239311Cdy.c.getValue();
                if (value == null) {
                    value = new ArrayList<>();
                }
                if (value.contains(String.valueOf(bot.getUid()))) {
                    value.remove(String.valueOf(bot.getUid()));
                } else if (value.size() == c2239311Cdy.h) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c2239311Cdy.d);
                    Activity activityLJ = C1740710vI2.LJ();
                    if (activityLJ != null) {
                        DuxToast.showText(activityLJ, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114118, String.valueOf(ConversationExtKt.LJJJ(conversationLJII))));
                    }
                } else {
                    value.add(String.valueOf(bot.getUid()));
                }
                c2239311Cdy.c.setValue(value);
                InterfaceC2239331Ce0 interfaceC2239331Ce0 = c2239311Cdy.i;
                if (interfaceC2239331Ce0 != null) {
                    interfaceC2239331Ce0.update();
                }
            }
        }
        i2();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            r6 = this;
            kotlin.Lazy r0 = r6.g
            java.lang.Object r5 = r0.getValue()
            X.1Cdy r5 = (X.C2239311Cdy) r5
            r4 = 0
            r3 = 0
            r2 = 1
            if (r5 == 0) goto L3e
            com.ss.android.ugc.aweme.im.sdk.group.invite.Bot r0 = r6.h
            if (r0 == 0) goto L3c
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto L3c
            java.lang.String r1 = r0.toString()
        L1b:
            java.util.List<java.lang.String> r0 = r5.b
            if (r0 == 0) goto L3e
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r1)
            if (r0 != r2) goto L3e
            android.view.View r1 = r6.itemView
            if (r1 == 0) goto L2f
            r0 = 1051595899(0x3eae147b, float:0.34)
            r1.setAlpha(r0)
        L2f:
            android.view.View r0 = r6.itemView
            if (r0 == 0) goto L36
            r0.setEnabled(r3)
        L36:
            android.widget.ImageView r0 = r6.f
            r0.setSelected(r2)
            return
        L3c:
            r1 = r4
            goto L1b
        L3e:
            kotlin.Lazy r0 = r6.g
            java.lang.Object r1 = r0.getValue()
            X.1Cdy r1 = (X.C2239311Cdy) r1
            if (r1 == 0) goto L7f
            com.ss.android.ugc.aweme.im.sdk.group.invite.Bot r0 = r6.h
            if (r0 == 0) goto L56
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto L56
            java.lang.String r4 = r0.toString()
        L56:
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.String>> r0 = r1.c
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L7f
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r4)
            if (r0 != r2) goto L7f
            r0 = 1
        L67:
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L81
            android.view.View r0 = r6.itemView
            if (r0 == 0) goto L72
            r0.setAlpha(r1)
        L72:
            android.view.View r0 = r6.itemView
            if (r0 == 0) goto L79
            r0.setEnabled(r2)
        L79:
            android.widget.ImageView r0 = r6.f
            r0.setSelected(r2)
            return
        L7f:
            r0 = 0
            goto L67
        L81:
            android.view.View r0 = r6.itemView
            if (r0 == 0) goto L88
            r0.setAlpha(r1)
        L88:
            android.view.View r0 = r6.itemView
            if (r0 == 0) goto L8f
            r0.setEnabled(r2)
        L8f:
            android.widget.ImageView r0 = r6.f
            r0.setSelected(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiViewHolder.i2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInviteAiViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View contentLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg);
        this.a = contentLayout;
        this.b = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.des);
        GroupDuxTagsLayout tagLayout = (GroupDuxTagsLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k9__res_0x7f0a4c3b);
        this.e = tagLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dh3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(itemView, 238));
        Intrinsics.checkNotNullExpressionValue(contentLayout, "contentLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentLayout, new ACListenerS40S0100000_2(this, 2740));
        Intrinsics.checkNotNullExpressionValue(tagLayout, "tagLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tagLayout, new ACListenerS40S0100000_2(this, 2741));
    }
}
