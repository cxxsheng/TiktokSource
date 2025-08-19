package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.noticereply;

import X.C0MTS;
import X.C0MYQ;
import X.C1722340uoP;
import X.C1726060uuP;
import X.C1743720vMt;
import X.C2249421CuH;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC1745750vQA;
import X.ViewOnTouchListenerC1745780vQD;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.noticereply.ModularNoticeReplyVH;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ModularNoticeReplyVH extends BasicViewHolder<C0MTS> {
    public IMMsgTextView M4;
    public ModularNoticeReplyContent N4;
    public TextContent O4;
    public final RecyclerView P4;
    public final AdapterController<Message> Q4;
    public final Lazy R4;
    public int S4;
    public View T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o4() {
        ModularNoticeReplyContent modularNoticeReplyContent;
        String schema;
        T t2 = this.v2;
        if (t2 != 0 && t2.LIZIZ() && (modularNoticeReplyContent = (ModularNoticeReplyContent) t2.LIZIZ) != null && (schema = modularNoticeReplyContent.getSchema()) != null) {
            try {
                if (schema.length() != 0) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getSocialNotice().LJJIJIIJIL();
                    String strLIZ = IMExtKt.LIZ(schema, "notice_enter_notification_enter_from", "chat");
                    platformAbility.getSocialNotice().LJLJJLL();
                    platformAbility.getSocialNotice().LJJLIIIJILLIZJL();
                    C1726060uuP.LIZIZ(IMExtKt.LIZ(strLIZ, "notice_enter_notification_enter_method", "old_enter_log"), "modular_notice_reply");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.not24.mod17", "sincl", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "jump failed";
                }
                IMLog.LIZJ(message);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.S4 = C1743720vMt.LIZ(0, context, false);
        this.M4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xe8);
        this.T4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.view_stub_ref_msg_content);
        IMMsgTextView iMMsgTextView = this.M4;
        if (iMMsgTextView != null) {
            iMMsgTextView.setMaxWidthPx(this.S4);
        }
        View view = this.T4;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2446));
        }
        View view2 = this.T4;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, new View.OnLongClickListener() { // from class: X.051g
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view3);
                    }
                    OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC13273051g.class.getName());
                    return LIZ(this, view3);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13273051g viewOnLongClickListenerC13273051g, View view3) {
                    boolean zHandleContentLongClick;
                    View view4;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13273051g.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.not24.ModularNoticeReplyVH$initClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_noticereply_ModularNoticeReplyVH$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    ModularNoticeReplyVH modularNoticeReplyVH = viewOnLongClickListenerC13273051g.a;
                    ContentViewContainer contentViewContainer = modularNoticeReplyVH.x;
                    if (contentViewContainer != null && (view4 = contentViewContainer.LIZ) != null) {
                        zHandleContentLongClick = modularNoticeReplyVH.handleContentLongClick(view4);
                    } else {
                        zHandleContentLongClick = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zHandleContentLongClick);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMMsgTextView iMMsgTextView = this.M4;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LJIIIIZZ(iMMsgTextView, Z2(), this.O4, this);
        }
        return e4(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModularNoticeReplyVH(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.P4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.Q4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.R4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(itemView, this, 25));
        InjectionViewModelKt.LIZJ(this, "text_once_view_manager");
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        new ViewOnTouchListenerC1745780vQD((Activity) context, new InterfaceC1745750vQA() { // from class: X.0MXm
            @Override // X.InterfaceC1745750vQA
            public void onDeliverEvent(MotionEvent motionEvent) {
                this.LIZ.onDeliverEvent(motionEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZ(MotionEvent motionEvent) {
                View view;
                ModularNoticeReplyVH modularNoticeReplyVH = this.LIZ;
                ContentViewContainer contentViewContainer = modularNoticeReplyVH.x;
                if (contentViewContainer != null && (view = contentViewContainer.LIZ) != null) {
                    modularNoticeReplyVH.handleContentLongClick(view);
                }
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.o4();
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent currentDownEvent) {
                Intrinsics.checkNotNullParameter(currentDownEvent, "currentDownEvent");
                this.LIZ.doubleTap(currentDownEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MXl
            public final boolean LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0MXk
            public final /* synthetic */ ModularNoticeReplyVH LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIIZ.O4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                ModularNoticeReplyVH modularNoticeReplyVH = this.LJIIIZ;
                IMMsgTextView iMMsgTextView = modularNoticeReplyVH.M4;
                if (iMMsgTextView != null) {
                    IMMsgTextViewKt.LIZIZ(iMMsgTextView, modularNoticeReplyVH.O4);
                }
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String text;
        String refText;
        IMMsgTextView iMMsgTextView;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ModularNoticeReplyContent modularNoticeReplyContent = (ModularNoticeReplyContent) item.LIZIZ;
        this.N4 = modularNoticeReplyContent;
        TextContent textContent = new TextContent();
        View view = null;
        if (modularNoticeReplyContent != null) {
            text = modularNoticeReplyContent.getText();
        } else {
            text = null;
        }
        textContent.setText(text);
        this.O4 = textContent;
        if (this.n4 != null && (iMMsgTextView = this.M4) != null) {
            IMMsgTextViewKt.LJII(iMMsgTextView, Z2(), textContent, this.p2, false, this.u2, null, null, 96);
        }
        bindExtraMentionTips(null, 11.0f);
        ModularNoticeReplyContent modularNoticeReplyContent2 = this.N4;
        if (modularNoticeReplyContent2 != null) {
            refText = modularNoticeReplyContent2.getRefText();
        } else {
            refText = null;
        }
        View view2 = this.T4;
        if (view2 != null) {
            C0MYQ c0myq = new C0MYQ(view2);
            if (refText == null) {
                refText = "";
            }
            c0myq.LIZ(this.S4, Z2().getConversationId(), refText, Z2().isSelf(), this.p2);
            C2249421CuH.LIZIZ(c0myq, this.M4, false);
            IMMsgTextView iMMsgTextView2 = this.M4;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setGravity(8388611);
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        }
        C2249421CuH.LIZ(view, this.M4, (C1722340uoP) this.R4.getValue(), false, Z2().isSelf(), this.p2, isWallpaperFinalSet(), this.v, this.w);
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZJ(!Z2().isRecalled());
        }
        IMMsgTextView iMMsgTextView3 = this.M4;
        if (iMMsgTextView3 != null) {
            iMMsgTextView3.setFocusable(true);
        }
        IMMsgTextView iMMsgTextView4 = this.M4;
        if (iMMsgTextView4 != null) {
            iMMsgTextView4.setFocusableInTouchMode(true);
        }
    }
}
