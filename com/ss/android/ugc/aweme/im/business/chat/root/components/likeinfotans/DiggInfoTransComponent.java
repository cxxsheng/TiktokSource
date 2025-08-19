package com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans;

import X.C0MYF;
import X.C1716840ufX;
import X.C1716850ufY;
import X.C1723450uqC;
import X.InterfaceC1719440ujj;
import X.InterfaceC577420Me1;
import Y.AObjectS171S0100000_34;
import android.content.DialogInterface;
import android.text.Editable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.DiggInfoTransComponent;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class DiggInfoTransComponent extends BaseImComponent {
    public final GroupSessionInfo g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10516m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Conversation LJIJ() {
        return C1723450uqC.LIZ().LJII(this.g.getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        ((LiveData) this.p.getValue()).observe(this, new AObjectS171S0100000_34(this, 94));
    }

    public final boolean LJIJJ(C0MYF item) {
        String strLJJJJZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Message message = item.LIZ;
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJIJ);
        } else {
            strLJJJJZ = null;
        }
        return Intrinsics.areEqual(strLJJJJZ, String.valueOf(message.getSender()));
    }

    public DiggInfoTransComponent(GroupSessionInfo session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.g = session;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(594));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(593));
        session.getConversationId();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 605));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 610));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 606));
        this.f10516m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 609));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 608));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 607));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(679));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJI(Message message, String str, final Function0<Unit> function0) {
        boolean z;
        InterfaceC1719440ujj interfaceC1719440ujj;
        IInputFuncCompatible iInputFuncCompatible;
        RefMsgApi refMsgApi;
        QuickReplyApi quickReplyApi;
        EditingMsgApi editingMsgApi;
        LiveData<C1716840ufX> liveDataEditingMsgEvent;
        C1716840ufX value;
        LiveData<C1716850ufY> liveDataRefMsgEvent;
        C1716850ufY value2;
        Editable editText;
        final String str2 = str;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = message;
        if (message != 0 && message.isRecalled()) {
            z = true;
        } else {
            z = false;
        }
        if (z || (message != 0 && message.isDeleted())) {
            objectRef.element = null;
        }
        final HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "is_urge_for_like");
        if (!ImInputDrawerExp.LIZ(Integer.valueOf(this.g.getChatType())) ? !((interfaceC1719440ujj = (InterfaceC1719440ujj) this.j.getValue()) == null || interfaceC1719440ujj.draftContentIsEmpty()) : !(((iInputFuncCompatible = (IInputFuncCompatible) this.l.getValue()) == null || (editText = iInputFuncCompatible.getEditText()) == null || editText.length() <= 0) && (((refMsgApi = (RefMsgApi) this.f10516m.getValue()) == null || (liveDataRefMsgEvent = refMsgApi.refMsgEvent()) == null || (value2 = liveDataRefMsgEvent.getValue()) == null || !value2.a) && (((quickReplyApi = (QuickReplyApi) this.n.getValue()) == null || !quickReplyApi.hasContent()) && ((editingMsgApi = (EditingMsgApi) this.o.getValue()) == null || (liveDataEditingMsgEvent = editingMsgApi.editingMsgEvent()) == null || (value = liveDataEditingMsgEvent.getValue()) == null || value.a == null))))) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getActivity());
            builder.setTitle(R.string.__res_0x7f1142fd);
            builder.setPositiveButton(R.string.__res_0x7f11120a, new DialogInterface.OnClickListener() { // from class: X.0ujg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler, "DiggInfoTransComponent$innerGotoWriteMsg$1_onClick_handler");
                    final DiggInfoTransComponent diggInfoTransComponent = this.a;
                    final Ref.ObjectRef<Message> objectRef2 = objectRef;
                    final String str3 = str2;
                    final HashMap<String, String> map2 = map;
                    final Function0<Unit> function02 = function0;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0ujf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = "";
                            if (ImInputDrawerExp.LIZ(Integer.valueOf(diggInfoTransComponent.g.getChatType()))) {
                                RefMsgApi refMsgApi2 = (RefMsgApi) diggInfoTransComponent.f10516m.getValue();
                                if (refMsgApi2 != null) {
                                    Message message2 = objectRef2.element;
                                    String str5 = str3;
                                    if (str5 != null) {
                                        str4 = str5;
                                    }
                                    refMsgApi2.onReferenceMsg(message2, str4, map2, null);
                                }
                            } else {
                                InterfaceC577420Me1 interfaceC577420Me1 = (InterfaceC577420Me1) diggInfoTransComponent.k.getValue();
                                if (interfaceC577420Me1 != null) {
                                    Message message3 = objectRef2.element;
                                    String str6 = str3;
                                    if (str6 != null) {
                                        str4 = str6;
                                    }
                                    interfaceC577420Me1.onReferenceMsg(message3, str4, map2);
                                }
                            }
                            function02.invoke();
                        }
                    }, 500L);
                }
            });
            builder.setNegativeButton(R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null);
            builder.create().showDmtDialog();
            return;
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.g.getChatType()))) {
            RefMsgApi refMsgApi2 = (RefMsgApi) this.f10516m.getValue();
            if (refMsgApi2 != null) {
                Message message2 = (Message) objectRef.element;
                if (str2 == null) {
                    str2 = "";
                }
                refMsgApi2.onReferenceMsg(message2, str2, map, null);
            }
        } else {
            InterfaceC577420Me1 interfaceC577420Me1 = (InterfaceC577420Me1) this.k.getValue();
            if (interfaceC577420Me1 != null) {
                Message message3 = (Message) objectRef.element;
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC577420Me1.onReferenceMsg(message3, str2, map);
            }
        }
        function0.invoke();
    }
}
