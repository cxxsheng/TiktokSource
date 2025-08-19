package kotlin.jvm.internal;

import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RedPacketEditorCompileFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.flow.EditorClosePageAfterCompileFlowControl;
import com.ss.android.ugc.aweme.tools.infini.flow.IMEmojiEditFlowControl;
import com.ss.android.ugc.aweme.tools.infini.flow.IMRedPacketEditorCompileAndClosePageFlowControl;
import com.ss.android.ugc.aweme.tools.infini.flow.PoiCommentEditorCompileAndClosePageFlowControl;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS0S1411000_16 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1411000_16 aLambdaS0S1411000_16) {
        IImEmojiService emojiService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getEmojiService();
        List<? extends MediaModel> list = (List) aLambdaS0S1411000_16.l3;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS0S1411000_16.l2;
        final IMEmojiEditFlowControl iMEmojiEditFlowControl = (IMEmojiEditFlowControl) aLambdaS0S1411000_16.l4;
        final IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS0S1411000_16.l1;
        final String str = aLambdaS0S1411000_16.s0;
        final boolean z = aLambdaS0S1411000_16.z5;
        final int i = aLambdaS0S1411000_16.i6;
        emojiService.addEmojis(list, new ISimpleCallback() { // from class: X.0QV3
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback
            public final void callback(Object obj) {
                PublishNoLandingStack publishNoLandingStack;
                Boolean bool = (Boolean) obj;
                InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                if (bool.booleanValue()) {
                    FlowConfig flowConfig = iMEmojiEditFlowControl.c.getCreationData().getFlowConfig();
                    if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                        publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(431));
                    }
                    IFlowResultCallback iFlowResultCallback2 = iFlowResultCallback;
                    String str2 = str;
                    iMEmojiEditFlowControl.getClass();
                    FlowPage flowPage = FlowPage.EDITOR;
                    iMEmojiEditFlowControl.getClass();
                    IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback2, str2, flowPage, "IMEmojiEditFlowControl", z, i, null, null, 64, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1411000_16 aLambdaS0S1411000_16) {
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) ((Ref.ObjectRef) aLambdaS0S1411000_16.l2).element;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS0S1411000_16.l1;
        String str = aLambdaS0S1411000_16.s0;
        ((PoiCommentEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
        FlowPage flowPage = FlowPage.EDITOR;
        ((PoiCommentEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
        IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, str, flowPage, "POICommentEditorCompileAndClosePageFlowControl", aLambdaS0S1411000_16.z5, aLambdaS0S1411000_16.i6, (IFlowResult) aLambdaS0S1411000_16.l3, null, 64, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1411000_16 aLambdaS0S1411000_16) {
        PublishNoLandingStack publishNoLandingStack;
        FlowConfig flowConfig = ((EditorClosePageAfterCompileFlowControl) aLambdaS0S1411000_16.l4).c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(429));
        }
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) ((Ref.ObjectRef) aLambdaS0S1411000_16.l2).element;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS0S1411000_16.l1;
        String str = aLambdaS0S1411000_16.s0;
        ((EditorClosePageAfterCompileFlowControl) aLambdaS0S1411000_16.l4).getClass();
        FlowPage flowPage = FlowPage.EDITOR;
        ((EditorClosePageAfterCompileFlowControl) aLambdaS0S1411000_16.l4).getClass();
        IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, str, flowPage, "EditorClosePageAfterCompileFlowControl", aLambdaS0S1411000_16.z5, aLambdaS0S1411000_16.i6, (IFlowResult) aLambdaS0S1411000_16.l3, null, 64, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1411000_16 aLambdaS0S1411000_16) {
        PublishNoLandingStack publishNoLandingStack;
        ThreadExtensionKt.LIZ(((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).e);
        InterfaceC679930Qey interfaceC679930Qey = ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).d;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        FlowConfig flowConfig = ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(433));
        }
        if ((((IFlowResult) aLambdaS0S1411000_16.l3) instanceof EditorCompileFlowResult) && (((Serializable) aLambdaS0S1411000_16.l2) instanceof String)) {
            IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS0S1411000_16.l1;
            String str = aLambdaS0S1411000_16.s0;
            ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
            FlowPage flowPage = FlowPage.EDITOR;
            ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, str, flowPage, "IMRPEditorCompileAndClosePageFlowControl", aLambdaS0S1411000_16.z5, aLambdaS0S1411000_16.i6, new RedPacketEditorCompileFlowResult(((EditorCompileFlowResult) ((IFlowResult) aLambdaS0S1411000_16.l3)).getResult(), ((EditorCompileFlowResult) ((IFlowResult) aLambdaS0S1411000_16.l3)).getMusicId(), CreationReviewerExtKt.LJJIJIIJI(((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).c.getCreationData())), null, 64, null);
        } else {
            IFlowResultCallback iFlowResultCallback2 = (IFlowResultCallback) aLambdaS0S1411000_16.l1;
            String str2 = aLambdaS0S1411000_16.s0;
            ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
            FlowPage flowPage2 = FlowPage.EDITOR;
            ((IMRedPacketEditorCompileAndClosePageFlowControl) aLambdaS0S1411000_16.l4).getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback2, str2, flowPage2, "IMRPEditorCompileAndClosePageFlowControl", aLambdaS0S1411000_16.z5, aLambdaS0S1411000_16.i6, (IFlowResult) aLambdaS0S1411000_16.l3, null, 64, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1411000_16(EditorClosePageAfterCompileFlowControl editorClosePageAfterCompileFlowControl, EditorClosePageAfterCompileFlowControl editorClosePageAfterCompileFlowControl2, Ref.ObjectRef<InterfaceC679930Qey> objectRef, IFlowResultCallback iFlowResultCallback, String str, boolean z, int i, IFlowResult iFlowResult) {
        super(0);
        this.$t = iFlowResult;
        this.l4 = editorClosePageAfterCompileFlowControl;
        this.l2 = editorClosePageAfterCompileFlowControl2;
        this.l1 = objectRef;
        this.s0 = iFlowResultCallback;
        this.z5 = str;
        this.i6 = z ? 1 : 0;
        this.l3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1411000_16(List list, List<MediaModel> list2, Ref.ObjectRef<InterfaceC679930Qey> objectRef, IMEmojiEditFlowControl iMEmojiEditFlowControl, IFlowResultCallback iFlowResultCallback, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l3 = list;
        this.l2 = list2;
        this.l4 = objectRef;
        this.l1 = iMEmojiEditFlowControl;
        this.s0 = iFlowResultCallback;
        this.z5 = str;
        this.i6 = z ? 1 : 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1411000_16(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC679930Qey> objectRef2, IFlowResultCallback iFlowResultCallback, String str, PoiCommentEditorCompileAndClosePageFlowControl poiCommentEditorCompileAndClosePageFlowControl, boolean z, int i, IFlowResult iFlowResult) {
        super(0);
        this.$t = iFlowResult;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.s0 = iFlowResultCallback;
        this.l4 = str;
        this.z5 = poiCommentEditorCompileAndClosePageFlowControl;
        this.i6 = z ? 1 : 0;
        this.l3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1411000_16(IMRedPacketEditorCompileAndClosePageFlowControl iMRedPacketEditorCompileAndClosePageFlowControl, IFlowResult iFlowResult, Serializable serializable, IFlowResultCallback iFlowResultCallback, String str, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l4 = iMRedPacketEditorCompileAndClosePageFlowControl;
        this.l3 = iFlowResult;
        this.l2 = serializable;
        this.l1 = iFlowResultCallback;
        this.s0 = str;
        this.z5 = z;
        this.i6 = i;
    }
}
