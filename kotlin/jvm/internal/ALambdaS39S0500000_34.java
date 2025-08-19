package kotlin.jvm.internal;

import X.C05I4;
import X.C0MPA;
import X.C1710740uVh;
import X.C1724620us5;
import X.C1730040v0p;
import X.C1733220v5x;
import X.C1745370vPY;
import X.C1746200vQt;
import X.C1752420vav;
import X.C1847130y3g;
import X.C1853680yEF;
import X.C20437114rG;
import X.C20437814rN;
import X.C559630LqQ;
import X.InterfaceC1710670uVa;
import X.InterfaceC557060LmH;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.ShareStateRecordCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ALambdaS39S0500000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0500000_34 aLambdaS39S0500000_34, Object obj) {
        C1752420vav bindEmojiByPreloadV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiByPreloadV2, "$this$bindEmojiByPreloadV2");
        bindEmojiByPreloadV2.LIZ = (RemoteImageView) aLambdaS39S0500000_34.l1;
        bindEmojiByPreloadV2.LIZLLL = ((EmojiContent) aLambdaS39S0500000_34.l0).getImageType();
        bindEmojiByPreloadV2.LJIIIIZZ = ((EmojiContent) aLambdaS39S0500000_34.l0).emojiType;
        bindEmojiByPreloadV2.LJIIL = (C1746200vQt) aLambdaS39S0500000_34.l3;
        bindEmojiByPreloadV2.LJII = true;
        bindEmojiByPreloadV2.LJIIJ = (Drawable) aLambdaS39S0500000_34.l2;
        bindEmojiByPreloadV2.LJIIJJI = ((GifCellUI) aLambdaS39S0500000_34.l4).isClickSend();
        if (ImAbChatRoomScrollOptimizeV1.LIZIZ() && ((EmojiContent) aLambdaS39S0500000_34.l0).getSpecialResourceType() != 5) {
            bindEmojiByPreloadV2.LJIIIZ = false;
        }
        final EmojiContent emojiContent = (EmojiContent) aLambdaS39S0500000_34.l0;
        final GifCellUI gifCellUI = (GifCellUI) aLambdaS39S0500000_34.l4;
        bindEmojiByPreloadV2.LJIILJJIL = new BaseControllerListener<ImageInfo>() { // from class: X.0vaw
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj2, Animatable animatable) {
                final AnimatedDrawable2 animatedDrawable2;
                final ImageInfo imageInfo = (ImageInfo) obj2;
                Intrinsics.checkNotNullParameter(id, "id");
                super.onFinalImageSet(id, imageInfo, animatable);
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
                        final GifCellUI gifCellUI2 = gifCellUI;
                        ((AnimatedDrawable2) animatable).setDrawListener(new InterfaceC1891030zCU() { // from class: X.0vb0
                            @Override // X.InterfaceC1891030zCU
                            public final void LIZ(boolean z, long j, long j2, long j3) {
                                List<Long> list = ImDropMonitor.LIZ;
                                long j4 = 1000;
                                ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(gifCellUI2, animatedDrawable2, imageInfo, 30));
                            }
                        });
                    }
                    if (ImAbChatRoomScrollOptimizeV1.LIZIZ() && emojiContent.getSpecialResourceType() != 5) {
                        ChatRoomScrollTaskServiceLogic scrollService = gifCellUI.getScrollService();
                        if (scrollService != null) {
                            scrollService.LJIIZILJ(gifCellUI.scrollTask);
                        }
                        gifCellUI.scrollTask = C1752610vbE.LIZ(animatedDrawable2);
                        ChatRoomScrollTaskServiceLogic scrollService2 = gifCellUI.getScrollService();
                        if (scrollService2 != null) {
                            scrollService2.LJIILLIIL(gifCellUI.scrollTask);
                        }
                    }
                }
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0500000_34 aLambdaS39S0500000_34, Object obj) {
        C1752420vav bindEmojiByPreloadV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiByPreloadV2, "$this$bindEmojiByPreloadV2");
        bindEmojiByPreloadV2.LIZ = (RemoteImageView) aLambdaS39S0500000_34.l1;
        bindEmojiByPreloadV2.LIZLLL = ((EmojiContent) aLambdaS39S0500000_34.l0).getImageType();
        bindEmojiByPreloadV2.LJIIIIZZ = ((EmojiContent) aLambdaS39S0500000_34.l0).emojiType;
        bindEmojiByPreloadV2.LJIIL = (C1746200vQt) aLambdaS39S0500000_34.l3;
        bindEmojiByPreloadV2.LJII = true;
        bindEmojiByPreloadV2.LJIIJ = (Drawable) aLambdaS39S0500000_34.l2;
        bindEmojiByPreloadV2.LJIIJJI = ((GifViewHolder) aLambdaS39S0500000_34.l4).v4();
        if (ImAbChatRoomScrollOptimizeV1.LIZIZ() && ((EmojiContent) aLambdaS39S0500000_34.l0).getSpecialResourceType() != 5) {
            bindEmojiByPreloadV2.LJIIIZ = false;
            final GifViewHolder gifViewHolder = (GifViewHolder) aLambdaS39S0500000_34.l4;
            bindEmojiByPreloadV2.LJIILJJIL = new BaseControllerListener<ImageInfo>() { // from class: X.0vay
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, Object obj2, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    super.onFinalImageSet(id, obj2, animatable);
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    if (animatedDrawable2 != null) {
                        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = (ChatRoomScrollTaskServiceLogic) gifViewHolder.k5.getValue();
                        if (chatRoomScrollTaskServiceLogic != null) {
                            chatRoomScrollTaskServiceLogic.LJIIZILJ(gifViewHolder.n5);
                        }
                        gifViewHolder.n5 = C1752610vbE.LIZ(animatedDrawable2);
                        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic2 = (ChatRoomScrollTaskServiceLogic) gifViewHolder.k5.getValue();
                        if (chatRoomScrollTaskServiceLogic2 != null) {
                            chatRoomScrollTaskServiceLogic2.LJIILLIIL(gifViewHolder.n5);
                        }
                    }
                }
            };
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0500000_34 aLambdaS39S0500000_34, Object obj) {
        Context newContext = (Context) obj;
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        int stubOrContainerId = ((InterfaceC1710670uVa) aLambdaS39S0500000_34.l3).getStubOrContainerId();
        Class<?> cls = ((InterfaceC1710670uVa) aLambdaS39S0500000_34.l3).getClass();
        List list = (List) ((ConcurrentHashMap) aLambdaS39S0500000_34.l2).get(Integer.valueOf(stubOrContainerId));
        if (list != null) {
            list.add(cls);
        } else {
            ((ConcurrentHashMap) aLambdaS39S0500000_34.l2).put(Integer.valueOf(stubOrContainerId), CollectionsKt__CollectionsKt.mutableListOf(cls));
        }
        if (((ConcurrentHashMap) aLambdaS39S0500000_34.l0).get(cls) != null) {
            C559630LqQ.LJFF("multiple CellHolder of " + cls, true, false, false, 12);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS39S0500000_34.l0;
        InterfaceC1710670uVa interfaceC1710670uVa = (InterfaceC1710670uVa) aLambdaS39S0500000_34.l3;
        InterfaceC581950MlK holderContext = (InterfaceC581950MlK) aLambdaS39S0500000_34.l1;
        ViewGroup parent = (ViewGroup) aLambdaS39S0500000_34.l4;
        Intrinsics.checkNotNullParameter(interfaceC1710670uVa, "<this>");
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        interfaceC1710670uVa.initContext(holderContext);
        List<Long> list2 = ImDropMonitor.LIZ;
        concurrentHashMap.put(cls, new C1710740uVh((View) ImDropMonitor.LJ(ActionType.CREATE_CELL_VIEW, new ALambdaS308S0300000_34(interfaceC1710670uVa, (InterfaceC1710670uVa<? extends C05I4>) newContext, (Context) parent, (ViewGroup) 4), new ALambdaS846S0100000_15(interfaceC1710670uVa, (InterfaceC1710670uVa<? extends C05I4>) 554)), ((InterfaceC1710670uVa) aLambdaS39S0500000_34.l3).getLayoutParams(), (InterfaceC1710670uVa) aLambdaS39S0500000_34.l3, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0500000_34 aLambdaS39S0500000_34, Object obj) {
        String str;
        int i;
        Integer num;
        C1745370vPY c1745370vPY = (C1745370vPY) obj;
        List list = (List) aLambdaS39S0500000_34.l0;
        SharePackage sharePackage = (SharePackage) aLambdaS39S0500000_34.l4;
        List<? extends IMContact> list2 = (List) aLambdaS39S0500000_34.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((IImShareCallback) it.next()).onShareSuccessWithUser(sharePackage, list2);
        }
        List<C1733220v5x> list3 = (List) aLambdaS39S0500000_34.l2;
        if (list3 != null) {
            C1847130y3g c1847130y3g = (C1847130y3g) aLambdaS39S0500000_34.l3;
            for (C1733220v5x c1733220v5x : list3) {
                ShareStateRecordCache shareStateRecordCache = C1853680yEF.LIZ;
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
                messageBuild.setUuid(UUID.randomUUID().toString());
                if (c1745370vPY != null) {
                    str = c1745370vPY.LIZIZ;
                } else {
                    str = null;
                }
                messageBuild.setConversationId(str);
                messageBuild.setConversationType(1);
                C20437814rN.LIZIZ();
                messageBuild.setMsgType(ClientBridgeImpl.LIZ.LJJIL(c1733220v5x));
                if (c1745370vPY != null && (num = c1745370vPY.LIZ) != null && num.intValue() == 0) {
                    i = 2;
                } else {
                    i = 3;
                }
                messageBuild.setMsgStatus(i);
                Intrinsics.checkNotNull(messageBuild);
                C1724620us5 mob = c1847130y3g.LIZ;
                Intrinsics.checkNotNullParameter(mob, "mob");
                C1730040v0p.LIZ.getClass();
                MessageSender.LIZ(messageBuild, mob);
                C1853680yEF.LIZ(messageBuild);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0500000_34(List list, List<IImShareCallback> list2, List<BaseContent> list3, SharePackage sharePackage, List<IMContact> list4, C1847130y3g c1847130y3g) {
        super(1);
        this.$t = c1847130y3g;
        this.l0 = list;
        this.l2 = list2;
        this.l4 = list3;
        this.l1 = sharePackage;
        this.l3 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0500000_34(RemoteImageView remoteImageView, EmojiContent emojiContent, C1746200vQt c1746200vQt, Drawable drawable, GifViewHolder gifViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = remoteImageView;
        this.l0 = emojiContent;
        this.l3 = c1746200vQt;
        this.l2 = drawable;
        this.l4 = gifViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0500000_34(RemoteImageView remoteImageView, EmojiContent emojiContent, C1746200vQt c1746200vQt, Drawable drawable, GifCellUI gifCellUI, int i) {
        super(1);
        this.$t = i;
        this.l1 = remoteImageView;
        this.l0 = emojiContent;
        this.l3 = c1746200vQt;
        this.l2 = drawable;
        this.l4 = gifCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0500000_34(InterfaceC1710670uVa interfaceC1710670uVa, InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa2, ConcurrentHashMap<Integer, List<Class<?>>> concurrentHashMap, ConcurrentHashMap<Class<?>, C1710740uVh> concurrentHashMap2, InterfaceC581950MlK interfaceC581950MlK, ViewGroup viewGroup) {
        super(1);
        this.$t = viewGroup;
        this.l3 = interfaceC1710670uVa;
        this.l2 = interfaceC1710670uVa2;
        this.l0 = concurrentHashMap;
        this.l1 = concurrentHashMap2;
        this.l4 = interfaceC581950MlK;
    }
}
