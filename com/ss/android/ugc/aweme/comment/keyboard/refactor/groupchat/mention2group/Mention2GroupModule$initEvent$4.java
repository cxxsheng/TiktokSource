package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import X.C0XNL;
import X.C1036370cy0;
import X.C1052020dNF;
import X.C1053070dOw;
import X.C1055690dTA;
import X.C1063060df3;
import X.C1063100df7;
import X.C1063110df8;
import X.C1063180dfF;
import X.C1063190dfG;
import X.C1064060dgf;
import X.InterfaceC1049550dJG;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS49S0110000_24;
import Y.ADListenerS431S0200000_24;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS50S0210000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$initEvent$4", f = "Mention2GroupModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class Mention2GroupModule$initEvent$4 extends SuspendLambda implements Function2<C1063060df3, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1063100df7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mention2GroupModule$initEvent$4(C1063100df7 c1063100df7, Continuation<? super Mention2GroupModule$initEvent$4> continuation) {
        super(2, continuation);
        this.this$0 = c1063100df7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Mention2GroupModule$initEvent$4 mention2GroupModule$initEvent$4 = new Mention2GroupModule$initEvent$4(this.this$0, continuation);
        mention2GroupModule$initEvent$4.L$0 = obj;
        return mention2GroupModule$initEvent$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063060df3 c1063060df3, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063060df3, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        Context context2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C1063060df3 c1063060df3 = (C1063060df3) this.L$0;
            final C1063100df7 c1063100df7 = this.this$0;
            c1063100df7.getClass();
            int i = C1063110df8.LIZ[c1063060df3.LIZ.ordinal()];
            if (i != 1) {
                String string = null;
                if (i != 2) {
                    if (i == 3) {
                        c1063100df7.LJJIJ(true);
                        DuxTextView duxTextView = c1063100df7.f2880m;
                        if (duxTextView != null) {
                            View view = c1063100df7.d;
                            if (view != null && (context2 = view.getContext()) != null) {
                                string = context2.getString(R.string.__res_0x7f11098f);
                            }
                            duxTextView.setText(string);
                        }
                        DuxTextView duxTextView2 = c1063100df7.f2880m;
                        if (duxTextView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(c1063060df3, c1063100df7, 22));
                        }
                        c1063100df7.p = "share_to_group";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c1063100df7.LJJIJ(true);
                    DuxTextView duxTextView3 = c1063100df7.f2880m;
                    if (duxTextView3 != null) {
                        View view2 = c1063100df7.d;
                        if (view2 != null && (context = view2.getContext()) != null) {
                            string = context.getString(R.string.__res_0x7f11098a);
                        }
                        duxTextView3.setText(string);
                    }
                    DuxTextView duxTextView4 = c1063100df7.f2880m;
                    if (duxTextView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupModule$updateUI$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                ViewEventTracker.onViewClick(view3);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view3);
                                } else {
                                    OperateMonitor.onClick(view3, Mention2GroupModule$updateUI$1.class.getName());
                                    LIZ(this, view3);
                                }
                            }

                            public static void LIZ(Mention2GroupModule$updateUI$1 mention2GroupModule$updateUI$1, View view3) {
                                String aid;
                                MentionEditText.MentionSpan[] mentionText;
                                String aid2;
                                String simpleName;
                                boolean zLJII;
                                int i2;
                                String string2;
                                mention2GroupModule$updateUI$1.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("zyh comment Mention2GroupModule click 点击去建群 ");
                                sb.append(((Mention2GroupViewModel) c1063100df7.a).ml1());
                                sb.append(' ');
                                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(c1063100df7.e.d);
                                if (awemeLIZIZ != null) {
                                    aid = awemeLIZIZ.getAid();
                                } else {
                                    aid = null;
                                }
                                sb.append(aid);
                                C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
                                C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                                C1055690dTA c1055690dTA = c1063100df7.e;
                                c1036370cy0.getClass();
                                InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
                                if (interfaceC1049550dJGLIZ != null) {
                                    interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
                                }
                                Context contextLJJ = c1063100df7.LJJ();
                                C1055690dTA c1055690dTA2 = c1063100df7.e;
                                String str = c1055690dTA2.q;
                                List<String> list = c1063060df3.LIZIZ;
                                Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(c1055690dTA2.d);
                                String strMl1 = ((Mention2GroupViewModel) c1063100df7.a).ml1();
                                MentionEditText mentionEditText = (MentionEditText) ((Mention2GroupViewModel) c1063100df7.a).j.getValue();
                                if (mentionEditText != null) {
                                    mentionText = mentionEditText.getMentionText();
                                } else {
                                    mentionText = null;
                                }
                                C1063100df7 c1063100df72 = c1063100df7;
                                final C1063190dfG c1063190dfG = new C1063190dfG(contextLJJ, str, list, awemeLIZIZ2, strMl1, mentionText, ((Mention2GroupViewModel) c1063100df72.a).i, null, c1063100df72.e, 128);
                                final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(c1063100df7, 219);
                                if (c1063190dfG.LIZ != null && c1063190dfG.LIZLLL != null) {
                                    if (C1064060dgf.LIZJ(c1063190dfG.LJ)) {
                                        Context context3 = c1063190dfG.LIZ;
                                        DuxToast.showText(context3, context3.getString(R.string.__res_0x7f11098e));
                                        C1053070dOw.LIZIZ("zyh comment Mention2GroupModule openSharePanel error editText is null or tooLong").LIZLLL();
                                    } else {
                                        final ShareParams shareParamsLIZ = C1064060dgf.LIZ(c1063190dfG);
                                        final CreateGroupParams createGroupParams = new CreateGroupParams();
                                        createGroupParams.setMemberList(CollectionsKt___CollectionsKt.toMutableList((Collection) c1063190dfG.LIZJ));
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        String str2 = c1063190dfG.LIZIZ;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        linkedHashMap.put("enter_from", str2);
                                        linkedHashMap.put("enter_method", "mention_to_group");
                                        createGroupParams.setMobExt(linkedHashMap);
                                        createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", c1063190dfG.LIZIZ), TuplesKt.to("enter_method", "mention_to_group"), TuplesKt.to("call_from", "Mention2GroupManager"), TuplesKt.to("qos_type", "direct_method")));
                                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                        C1055690dTA c1055690dTA3 = c1063190dfG.LJIIIIZZ;
                                        if (c1055690dTA3 != null) {
                                            zLJII = c1055690dTA3.LJII();
                                        } else {
                                            zLJII = false;
                                        }
                                        C1055690dTA c1055690dTA4 = c1063190dfG.LJIIIIZZ;
                                        if (c1055690dTA4 != null) {
                                            c1055690dTA4.LJIIL(true);
                                        }
                                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(c1063190dfG.LIZ);
                                        duxAlertDialogBuilder.title(c1063190dfG.LIZ.getString(R.string.__res_0x7f11098d));
                                        Context context4 = c1063190dfG.LIZ;
                                        List<String> list2 = c1063190dfG.LIZJ;
                                        Map<String, User> map = c1063190dfG.LJI;
                                        int size = list2.size();
                                        if (size < 2) {
                                            string2 = context4.getString(R.string.__res_0x7f11098d);
                                        } else {
                                            if (list2.size() > 2) {
                                                i2 = R.string.__res_0x7f11098c;
                                            } else {
                                                i2 = R.string.__res_0x7f11098b;
                                            }
                                            String string3 = context4.getString(i2);
                                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                            string2 = String.format(string3, Arrays.copyOf(new Object[]{C1064060dgf.LIZIZ(map.get(list2.get(0))), C1064060dgf.LIZIZ(map.get(list2.get(1))), Integer.valueOf(size)}, 3));
                                            Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                                        }
                                        duxAlertDialogBuilder.message(string2);
                                        duxAlertDialogBuilder.horizontalButton();
                                        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS49S0110000_24(c1063190dfG, zLJII, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                        final boolean z = zLJII;
                                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupHelper$openCreateGroupDialog$dialog$2
                                            @Override // android.content.DialogInterface.OnClickListener
                                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                                booleanRef.element = true;
                                                IExternalGroupService groupService = IMProxy.get().getGroupService();
                                                C1063190dfG c1063190dfG2 = c1063190dfG;
                                                groupService.LJJIJIIJI(c1063190dfG2.LIZ, shareParamsLIZ, createGroupParams, new ALambdaS50S0210000_24((Function1) aLambdaS908S0100000_24, (Function1<? super Conversation, Unit>) z, (boolean) c1063190dfG2, (C1063190dfG) 0));
                                            }
                                        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                        duxAlertDialogBuilder.onDismiss(new ADListenerS431S0200000_24(booleanRef, c1063190dfG, 0));
                                        duxAlertDialogBuilder.show();
                                        C1063180dfF.LIZ("mention_to_group_check", c1063190dfG.LIZIZ, "show", "create_group_to_share");
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("zyh comment Mention2GroupModule openCreateGroupDialog error ");
                                    Aweme aweme = c1063190dfG.LIZLLL;
                                    if (aweme != null) {
                                        aid2 = aweme.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    sb2.append(aid2);
                                    sb2.append(", ");
                                    sb2.append(c1063190dfG.LIZ);
                                    C1053070dOw.LIZIZ(StringBuilderCache.release(sb2)).LIZLLL();
                                }
                                String str3 = c1063100df7.e.q;
                                C1063180dfF.LIZ("mention_to_group_panel", str3, "show", "create_group_to_share");
                                C1063180dfF.LIZ("mention_to_group_panel", str3, "click", "create_group_to_share");
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(System.currentTimeMillis());
                                        sb3.append(",2,");
                                        sb3.append(mention2GroupModule$updateUI$1.toString());
                                        sb3.append(',');
                                        if (view3 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view3.getClass().getSimpleName();
                                        }
                                        sb3.append(simpleName);
                                        sb3.append(',');
                                        sb3.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb3.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.groupchat.mention2group.Mention2GroupModule$updateUI$1", "com_ss_android_ugc_aweme_comment_keyboard_refactor_groupchat_mention2group_Mention2GroupModule$updateUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    c1063100df7.p = "create_group_to_share";
                }
            } else {
                c1063100df7.p = "none";
                c1063100df7.LJJIJ(false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh comment Mention2GroupModule mention2GroupButton enter_from:");
            sb.append(this.this$0.e.q);
            C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
