package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C0LYA;
import X.C0MD6;
import X.C0MJ2;
import X.C0MO3;
import X.C0MYV;
import X.C0MZT;
import X.C1706600uP1;
import X.C1706610uP2;
import X.C1706620uP3;
import X.C1722340uoP;
import X.C1754270vdu;
import X.C548820LXp;
import X.C555440Ljf;
import X.C558100Lnx;
import X.C558110Lny;
import X.C571560MNb;
import X.C571770MNw;
import X.C571790MNy;
import X.C572030MOw;
import X.C575800MbP;
import X.C576290McC;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.call.ChatCallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;

/* loaded from: classes6.dex */
public final class BubbleSkinHelper {
    public static final BubbleSkinHelper LIZ;
    public static final String[] LIZIZ;
    public static final Pair<String, KFunction<Unit>>[] LIZJ;
    public static final HashMap<String, Integer> LIZLLL;
    public static boolean LJ;
    public static final C0MO3 LJFF;
    public static final C0MO3 LJI;

    public static Drawable LIZJ() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        try {
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161616");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
            }
            return new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatthemesettingpge.bub2", "chandgriinpcoldra1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    static {
        BubbleSkinHelper bubbleSkinHelper = new BubbleSkinHelper();
        LIZ = bubbleSkinHelper;
        LIZIZ = new String[]{"lt_view", "rt_view", "lb_view", "rb_view"};
        LIZJ = new Pair[]{TuplesKt.to("lt_view", new BubbleSkinHelper$tagToApplyParams$1(bubbleSkinHelper)), TuplesKt.to("rt_view", new BubbleSkinHelper$tagToApplyParams$2(bubbleSkinHelper)), TuplesKt.to("lb_view", new BubbleSkinHelper$tagToApplyParams$3(bubbleSkinHelper)), TuplesKt.to("rb_view", new BubbleSkinHelper$tagToApplyParams$4(bubbleSkinHelper))};
        String qualifiedName = Reflection.getOrCreateKotlinClass(GeneralNewVoiceViewHolder.class).getQualifiedName();
        Integer numValueOf = Integer.valueOf(R.id._4zs_res_0x7f0ac8b7);
        String qualifiedName2 = Reflection.getOrCreateKotlinClass(C0MJ2.class).getQualifiedName();
        Integer numValueOf2 = Integer.valueOf(R.id.content);
        MapsKt__MapsKt.hashMapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(TextOnlyViewHolder.class).getQualifiedName(), null), TuplesKt.to(Reflection.getOrCreateKotlinClass(C0MD6.class).getQualifiedName(), null), TuplesKt.to(Reflection.getOrCreateKotlinClass(C575800MbP.class).getQualifiedName(), null), TuplesKt.to(Reflection.getOrCreateKotlinClass(C0MZT.class).getQualifiedName(), null), TuplesKt.to(Reflection.getOrCreateKotlinClass(AITextStreamViewHolder.class).getQualifiedName(), null), TuplesKt.to(Reflection.getOrCreateKotlinClass(C571790MNy.class).getQualifiedName(), null), TuplesKt.to(qualifiedName, numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706600uP1.class).getQualifiedName(), numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706610uP2.class).getQualifiedName(), numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706620uP3.class).getQualifiedName(), numValueOf), TuplesKt.to(qualifiedName2, numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C558100Lnx.class).getQualifiedName(), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C558110Lny.class).getQualifiedName(), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C571560MNb.class).getQualifiedName(), Integer.valueOf(R.id.eds)));
        String qualifiedName3 = Reflection.getOrCreateKotlinClass(TextOnlyViewHolder.class).getQualifiedName();
        Integer numValueOf3 = Integer.valueOf(R.id._0a4_res_0x7f0aab8e);
        String qualifiedName4 = Reflection.getOrCreateKotlinClass(GeneralNewVoiceViewHolder.class).getQualifiedName();
        Integer numValueOf4 = Integer.valueOf(R.id.pr6);
        MapsKt__MapsKt.hashMapOf(TuplesKt.to(qualifiedName3, numValueOf3), TuplesKt.to(Reflection.getOrCreateKotlinClass(C0MD6.class).getQualifiedName(), numValueOf3), TuplesKt.to(Reflection.getOrCreateKotlinClass(C575800MbP.class).getQualifiedName(), numValueOf3), TuplesKt.to(Reflection.getOrCreateKotlinClass(C0MZT.class).getQualifiedName(), numValueOf3), TuplesKt.to(Reflection.getOrCreateKotlinClass(AITextStreamViewHolder.class).getQualifiedName(), numValueOf3), TuplesKt.to(qualifiedName4, numValueOf4), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706600uP1.class).getQualifiedName(), numValueOf4), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706610uP2.class).getQualifiedName(), numValueOf4), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1706620uP3.class).getQualifiedName(), numValueOf4), TuplesKt.to(Reflection.getOrCreateKotlinClass(C0MJ2.class).getQualifiedName(), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C558100Lnx.class).getQualifiedName(), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C558110Lny.class).getQualifiedName(), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C571560MNb.class).getQualifiedName(), Integer.valueOf(R.id.eds)));
        LIZLLL = new HashMap<>();
        LJ = true;
        LJFF = new C0MO3(UExKt.LIZIZ(30), UExKt.LIZIZ(30));
        LJI = new C0MO3(UExKt.LIZIZ(20), UExKt.LIZIZ(30));
    }

    public static void LJII(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (String str : LIZIZ) {
            LIZ.getClass();
            SimpleDraweeView simpleDraweeViewLJ = LJ(viewGroup, str);
            if (simpleDraweeViewLJ != null) {
                ViewExtensionKt.LIZIZ(simpleDraweeViewLJ);
            }
        }
    }

    public static void LJIILIIL(GradientDrawable gradientDrawable) {
        if (gradientDrawable != null) {
            try {
                if (TiktokSkinHelper.isNightMode()) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                } else {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatthemesettingpge.bub2", "uandgotbubdra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static Integer LJFF(RecyclerView.ViewHolder viewHolder) {
        View view;
        int id;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C571560MNb) {
            return Integer.valueOf(R.id.eds);
        }
        if (viewHolder instanceof ChatCallViewHolder) {
            return Integer.valueOf(R.id.pfu);
        }
        if (viewHolder instanceof C572030MOw) {
            return Integer.valueOf(R.id.ddd);
        }
        if (viewHolder instanceof GeneralNewVoiceViewHolder) {
            return Integer.valueOf(R.id._4zs_res_0x7f0ac8b7);
        }
        if (viewHolder instanceof TextOnlyViewHolder) {
            TextOnlyViewHolder textOnlyViewHolder = (TextOnlyViewHolder) viewHolder;
            C576290McC c576290McC = textOnlyViewHolder.T1;
            if (c576290McC != null && !c576290McC.LIZIZ()) {
                view = textOnlyViewHolder.z;
            } else {
                view = textOnlyViewHolder.P4;
            }
            if (view != null) {
                id = view.getId();
            } else {
                id = R.id.e3j;
            }
            return Integer.valueOf(id);
        }
        if (viewHolder instanceof C0MJ2) {
            return Integer.valueOf(R.id.dq0);
        }
        return null;
    }

    public static View LIZLLL(View view, Function1 condition) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (((Boolean) condition.invoke(view)).booleanValue()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                View viewLIZLLL = LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, condition);
                if (viewLIZLLL != null) {
                    return viewLIZLLL;
                }
            }
            return null;
        }
        return null;
    }

    public static SimpleDraweeView LJ(ViewGroup viewGroup, String str) {
        int childCount = viewGroup.getChildCount() - 1;
        SimpleDraweeView simpleDraweeView = null;
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(), str) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SimpleDraweeView)) {
                    simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
                if (i == childCount) {
                    break;
                }
                i++;
            }
        }
        return simpleDraweeView;
    }

    public static void LIZ(ViewGroup viewGroup, C0MO3 c0mo3, String str) {
        if (LJ(viewGroup, str) == null) {
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(viewGroup.getContext());
            simpleDraweeView.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.addViewWithTag()");
            simpleDraweeView.setTag(str);
            viewGroup.addView(simpleDraweeView, c0mo3.LIZ, c0mo3.LIZIZ);
        }
    }

    public static C1722340uoP LJI(Conversation conversation, Function0 bgContainerProvider, RecyclerView recyclerView) {
        ChatTheme chatThemeLIZ;
        ChatThemeBubble usingBubble;
        Intrinsics.checkNotNullParameter(bgContainerProvider, "bgContainerProvider");
        if (conversation == null || (chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation)) == null || (usingBubble = chatThemeLIZ.getUsingBubble()) == null || usingBubble.getGradientColorStart() == null || usingBubble.getGradientColorEnd() == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(usingBubble.getGradientColorStart());
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(usingBubble.getGradientColorEnd());
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb2));
        View view = (View) bgContainerProvider.invoke();
        if (view == null) {
            return null;
        }
        C1722340uoP c1722340uoP = new C1722340uoP(recyclerView, view, view);
        c1722340uoP.LIZ(TuplesKt.to(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2)));
        return c1722340uoP;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r9, android.graphics.drawable.Drawable r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZIZ(android.content.Context, android.graphics.drawable.Drawable, java.lang.String):void");
    }

    public static void LJIIJ(ViewGroup viewGroup, final View view, View view2, final ChatThemeBubble chatThemeBubble) {
        Pair[] pairArr;
        final int height = view.getHeight();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 64);
        C0MO3 c0mo3 = LJFF;
        LIZ(viewGroup, c0mo3, "lt_view");
        C0MO3 c0mo32 = LJI;
        LIZ(viewGroup, c0mo32, "rb_view");
        LIZ(viewGroup, c0mo3, "lb_view");
        LIZ(viewGroup, c0mo32, "rt_view");
        final int i = c0mo3.LIZ / 2;
        for (Pair<String, KFunction<Unit>> pair : LIZJ) {
            String first = pair.getFirst();
            KFunction<Unit> second = pair.getSecond();
            LIZ.getClass();
            SimpleDraweeView simpleDraweeViewLJ = LJ(viewGroup, first);
            if (simpleDraweeViewLJ != null) {
                ((Function4) second).invoke(simpleDraweeViewLJ, view, view2, Integer.valueOf(LJFF.LIZ / 2));
            }
        }
        if ((view2 instanceof ViewGroup) && view2 != null) {
            C0MYV.LIZJ(view2, new Function1<ViewGroup.MarginLayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper$renderBubbleIcon$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.ViewGroup.MarginLayoutParams r4) {
                    /*
                        r3 = this;
                        android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
                        java.lang.String r0 = "$this$updateLayoutParams"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble r0 = r2
                        if (r0 == 0) goto L11
                        java.lang.String r0 = r0.getLtUrl()
                        if (r0 != 0) goto L1b
                    L11:
                        com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble r0 = r2
                        if (r0 == 0) goto L38
                        java.lang.String r0 = r0.getLbUrL()
                        if (r0 == 0) goto L38
                    L1b:
                        int r2 = r3
                        android.view.View r0 = r4
                        android.content.Context r1 = r0.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r0 = 90
                        int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                        if (r2 >= r0) goto L38
                        int r0 = r5
                    L32:
                        r4.setMarginEnd(r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L38:
                        r0 = 0
                        goto L32
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper$renderBubbleIcon$2.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
        if (chatThemeBubble != null) {
            Pair pair2 = TuplesKt.to(chatThemeBubble.getLtUrl(), LJ(viewGroup, "lt_view"));
            Pair pair3 = TuplesKt.to(chatThemeBubble.getRtUrl(), LJ(viewGroup, "rt_view"));
            Pair pair4 = TuplesKt.to(chatThemeBubble.getLbUrL(), LJ(viewGroup, "lb_view"));
            Pair pair5 = TuplesKt.to(chatThemeBubble.getRbUrl(), LJ(viewGroup, "rb_view"));
            if (height > iLJI) {
                int i2 = 0;
                pairArr = new Pair[]{pair2, pair3, pair4, pair5};
                do {
                    View view3 = (View) pairArr[i2].getSecond();
                    if (view3 != null) {
                        ViewExtensionKt.LJIIIZ(view3);
                    }
                    i2++;
                } while (i2 < 4);
            } else {
                if (pair2.getFirst() != null) {
                    View view4 = (View) pair4.getSecond();
                    if (view4 != null) {
                        ViewExtensionKt.LIZIZ(view4);
                    }
                } else {
                    View view5 = (View) pair2.getSecond();
                    if (view5 != null) {
                        ViewExtensionKt.LIZIZ(view5);
                    }
                    pair2 = pair4;
                }
                if (pair5.getFirst() != null) {
                    View view6 = (View) pair3.getSecond();
                    if (view6 != null) {
                        ViewExtensionKt.LIZIZ(view6);
                    }
                    pair3 = pair5;
                } else {
                    View view7 = (View) pair5.getSecond();
                    if (view7 != null) {
                        ViewExtensionKt.LIZIZ(view7);
                    }
                }
                pairArr = new Pair[]{pair2, pair3};
            }
            for (Pair pair6 : pairArr) {
                if (pair6.getFirst() == null) {
                    View view8 = (View) pair6.getSecond();
                    if (view8 != null) {
                        ViewExtensionKt.LIZIZ(view8);
                    }
                } else {
                    View view9 = (View) pair6.getSecond();
                    if (view9 != null) {
                        ViewExtensionKt.LJIIIZ(view9);
                    }
                    C555440Ljf c555440Ljf = new C555440Ljf((ImageView) pair6.getSecond());
                    c555440Ljf.LIZ("cause_theme_bubble_icon");
                    String str = (String) pair6.getFirst();
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setUsePrivate(true);
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                }
            }
        }
    }

    public static void LJIIJJI(ViewGroup viewGroup, int i, Integer num, View view, Message message, RecyclerView recyclerView, View view2, boolean z, C571770MNw c571770MNw, boolean z2) {
        String conversationId;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (!IMChatThemeEntranceSettings.LIZ()) {
            return;
        }
        ChatThemeBubble usingBubble = null;
        if (message != null && message.getConversationId() != null) {
            if (!z2) {
                IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
                if (message != null) {
                    conversationId = message.getConversationId();
                } else {
                    conversationId = null;
                }
                ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, iGroupServiceLIZLLL.LJIJ(conversationId));
                if (chatThemeLIZ != null) {
                    usingBubble = chatThemeLIZ.getUsingBubble();
                }
            }
            boolean z3 = false;
            if ((message != null && message.isSelf()) || Intrinsics.areEqual(MsgExtKt.LIZ(message), Boolean.TRUE)) {
                z3 = true;
            }
            LJIIIIZZ(viewGroup, z3, i, num, 1, view, usingBubble, recyclerView, z, message, view2, c571770MNw);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(android.view.ViewGroup r13, boolean r14, int r15, java.lang.Integer r16, int r17, android.view.View r18, com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble r19, androidx.recyclerview.widget.RecyclerView r20, boolean r21, com.bytedance.im.core.model.Message r22, android.view.View r23, X.C571770MNw r24) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LJIIIIZZ(android.view.ViewGroup, boolean, int, java.lang.Integer, int, android.view.View, com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble, androidx.recyclerview.widget.RecyclerView, boolean, com.bytedance.im.core.model.Message, android.view.View, X.0MNw):void");
    }
}
