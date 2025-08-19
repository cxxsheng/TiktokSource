package kotlin.jvm.internal;

import X.C0MNO;
import X.C1748140vU1;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.EventBagWrapper;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.LogHelper;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMLowNetRefreshMsgListSetting;
import com.ss.android.ugc.aweme.im.abtest.IMfixTextMsgBlockSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture.SimplifyOnceViewPictureCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo.SimplifyOnceViewVideoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.BubbleSource;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS333S0300000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS333S0300000_13 aLambdaS333S0300000_13, Object obj, Object obj2) {
        TaskProvider taskProvider;
        TaskState oldState = (TaskState) obj;
        TaskItem newTaskItem = (TaskItem) obj2;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newTaskItem, "newTaskItem");
        List<? extends TaskProvider> list = (List) aLambdaS333S0300000_13.l1;
        if (list != null && (taskProvider = ((TaskService) aLambdaS333S0300000_13.l2).get(list, newTaskItem.getProviderKey())) != null) {
            taskProvider.onItemStateChanged(oldState, newTaskItem);
            ((EventBagWrapper) aLambdaS333S0300000_13.l0).sendTaskItemEvent(taskProvider, newTaskItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS333S0300000_13 aLambdaS333S0300000_13, Object obj, Object obj2) throws IOException {
        byte[] bytes = (byte[]) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ((RandomAccessFile) aLambdaS333S0300000_13.l2).write(bytes, 0, iIntValue);
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS333S0300000_13.l0;
        long j = longRef.element + iIntValue;
        longRef.element = j;
        ((Function1) aLambdaS333S0300000_13.l1).invoke(Long.valueOf(j));
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("direct download, read len=");
        sb.append(iIntValue);
        logHelper.v("Downloader", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS333S0300000_13 aLambdaS333S0300000_13, Object obj, Object obj2) {
        SimplifyOnceViewCellLogic simplifyOnceViewCellLogic;
        SimplifyOnceViewCellLogic simplifyOnceViewCellLogic2;
        ChatCallCellLogic chatCallCellLogic;
        VoiceAndTextContentCellLogic voiceAndTextContentCellLogic;
        CommentShareCellLogic commentShareCellLogic;
        WallpaperMaskCellLogic wallpaperMaskCellLogic;
        SimplifyOnceViewCellLogic simplifyOnceViewCellLogic3;
        SimplifyOnceViewCellLogic simplifyOnceViewCellLogic4;
        ChatCallCellLogic chatCallCellLogic2;
        VoiceAndTextContentCellLogic voiceAndTextContentCellLogic2;
        CommentShareCellLogic commentShareCellLogic2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String source = (String) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (zBooleanValue) {
            CellInteract cellInteractLIZ = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (commentShareCellLogic2 = (CommentShareCellLogic) cellInteractLIZ.LJIJI(CommentShareCellLogic.class)) != null) {
                commentShareCellLogic2.updateMsgBubbleShowState(true);
            }
            CellInteract cellInteractLIZ2 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && (voiceAndTextContentCellLogic2 = (VoiceAndTextContentCellLogic) cellInteractLIZ2.LJIJI(VoiceAndTextContentCellLogic.class)) != null) {
                voiceAndTextContentCellLogic2.updateMsgBubbleShowState(true);
            }
            CellInteract cellInteractLIZ3 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null && (chatCallCellLogic2 = (ChatCallCellLogic) cellInteractLIZ3.LJIJI(ChatCallCellLogic.class)) != null) {
                chatCallCellLogic2.updateMsgBubbleShowState(true);
            }
            CellInteract cellInteractLIZ4 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ4 != null && (simplifyOnceViewCellLogic4 = (SimplifyOnceViewCellLogic) cellInteractLIZ4.LJIJI(SimplifyOnceViewPictureCellLogic.class)) != null) {
                simplifyOnceViewCellLogic4.updateMsgBubbleShowState(true);
            }
            CellInteract cellInteractLIZ5 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ5 != null && (simplifyOnceViewCellLogic3 = (SimplifyOnceViewCellLogic) cellInteractLIZ5.LJIJI(SimplifyOnceViewVideoCellLogic.class)) != null) {
                simplifyOnceViewCellLogic3.updateMsgBubbleShowState(true);
            }
            CellInteract cellInteractLIZ6 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ6 != null && (wallpaperMaskCellLogic = (WallpaperMaskCellLogic) cellInteractLIZ6.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                wallpaperMaskCellLogic.setMaskViewVisiblity(false);
            }
            ((BgContentCellUI) aLambdaS333S0300000_13.l2).setBgContentViewVisibility(8);
            if (Intrinsics.areEqual(source, BubbleSource.NET.getValue()) && ((Boolean) IMLowNetRefreshMsgListSetting.LIZ.getValue()).booleanValue()) {
                LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                String strLJII = ChatBubbleHelper.LJII((Message) aLambdaS333S0300000_13.l1);
                if (strLJII == null) {
                    strLJII = "";
                }
                EventBusWrapper.post(new C0MNO(strLJII));
            }
        } else {
            ((BgContentCellUI) aLambdaS333S0300000_13.l2).resetItemViewLayoutParams((ViewGroup) aLambdaS333S0300000_13.l0);
            CellInteract cellInteractLIZ7 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ7 != null && (commentShareCellLogic = (CommentShareCellLogic) cellInteractLIZ7.LJIJI(CommentShareCellLogic.class)) != null) {
                commentShareCellLogic.updateMsgBubbleShowState(false);
            }
            CellInteract cellInteractLIZ8 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ8 != null && (voiceAndTextContentCellLogic = (VoiceAndTextContentCellLogic) cellInteractLIZ8.LJIJI(VoiceAndTextContentCellLogic.class)) != null) {
                voiceAndTextContentCellLogic.updateMsgBubbleShowState(false);
            }
            CellInteract cellInteractLIZ9 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ9 != null && (chatCallCellLogic = (ChatCallCellLogic) cellInteractLIZ9.LJIJI(ChatCallCellLogic.class)) != null) {
                chatCallCellLogic.updateMsgBubbleShowState(false);
            }
            CellInteract cellInteractLIZ10 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ10 != null && (simplifyOnceViewCellLogic2 = (SimplifyOnceViewCellLogic) cellInteractLIZ10.LJIJI(SimplifyOnceViewPictureCellLogic.class)) != null) {
                simplifyOnceViewCellLogic2.updateMsgBubbleShowState(false);
            }
            CellInteract cellInteractLIZ11 = ((BgContentCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ11 != null && (simplifyOnceViewCellLogic = (SimplifyOnceViewCellLogic) cellInteractLIZ11.LJIJI(SimplifyOnceViewVideoCellLogic.class)) != null) {
                simplifyOnceViewCellLogic.updateMsgBubbleShowState(false);
            }
            ((BgContentCellUI) aLambdaS333S0300000_13.l2).renderBubbleByThemeData(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS333S0300000_13 aLambdaS333S0300000_13, Object obj, Object obj2) {
        RefCellLogic refCellLogic;
        boolean z;
        TextOnlyState mState;
        Message msg;
        TextOnlyState mState2;
        TextOnlyState mState3;
        TextContent content;
        String text;
        TextContent content2;
        LinearLayout linearLayout;
        RefCellLogic refCellLogic2;
        WallpaperMaskCellLogic wallpaperMaskCellLogic;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String source = (String) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI((Message) aLambdaS333S0300000_13.l1);
        if (zBooleanValue && numLJI != null) {
            CellInteract cellInteractLIZ = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (wallpaperMaskCellLogic = (WallpaperMaskCellLogic) cellInteractLIZ.LJIJI(WallpaperMaskCellLogic.class)) != null) {
                wallpaperMaskCellLogic.setMaskViewVisiblity(false);
            }
            CellInteract cellInteractLIZ2 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && (refCellLogic2 = (RefCellLogic) cellInteractLIZ2.LJIJI(RefCellLogic.class)) != null) {
                refCellLogic2.setShowMsgBubble(true);
            }
            ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).setItemViewLayoutParams(numLJI.intValue());
            if (((Boolean) IMfixTextMsgBlockSetting.LIZ.getValue()).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ViewGroup textContentContainer = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getTextContentContainer();
                if ((textContentContainer instanceof LinearLayout) && (linearLayout = (LinearLayout) textContentContainer) != null) {
                    linearLayout.setGravity(17);
                }
            }
            IMMsgTextView textView = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getTextView();
            if (textView != null) {
                textView.LJ(0, 0, 0, 0);
            }
            IMMsgTextView textView2 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getTextView();
            String str = "";
            if (textView2 != null) {
                int iIntValue = numLJI.intValue();
                Message message = (Message) aLambdaS333S0300000_13.l1;
                TextOnlyState mState4 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMState();
                if (mState4 == null || (content2 = mState4.getContent()) == null || (text = content2.getText()) == null) {
                    text = "";
                }
                textView2.LIZLLL(iIntValue, message, text);
            }
            TextOnlyState mState5 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMState();
            if ((((mState5 != null && (content = mState5.getContent()) != null && content.getExternalRefInfo() != null) || ((mState = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMState()) != null && (msg = mState.getMsg()) != null && msg.getReferenceInfo() != null)) && (mState3 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMState()) != null && mState3.getRefCellNeedResetBg()) || ((mState2 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMState()) != null && mState2.getOtherCellNeedResetBg())) {
                ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getTextContentContainer().setBackgroundResource(0);
            }
            if (Intrinsics.areEqual(source, BubbleSource.NET.getValue()) && ((Boolean) IMLowNetRefreshMsgListSetting.LIZ.getValue()).booleanValue()) {
                String strLJII = ChatBubbleHelper.LJII((Message) aLambdaS333S0300000_13.l1);
                if (strLJII != null) {
                    str = strLJII;
                }
                EventBusWrapper.post(new C0MNO(str));
            }
        } else {
            CellInteract cellInteractLIZ3 = ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null && (refCellLogic = (RefCellLogic) cellInteractLIZ3.LJIJI(RefCellLogic.class)) != null) {
                refCellLogic.setShowMsgBubble(false);
            }
            ((TextOnlyCellUI) aLambdaS333S0300000_13.l2).resetItemViewLayoutParams((View) aLambdaS333S0300000_13.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS333S0300000_13(RandomAccessFile randomAccessFile, Ref.LongRef longRef, Function1 function1, int i) {
        super(2);
        this.$t = i;
        this.l2 = randomAccessFile;
        this.l0 = longRef;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS333S0300000_13(Message message, TextOnlyCellUI textOnlyCellUI, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = message;
        this.l2 = textOnlyCellUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS333S0300000_13(BgContentCellUI bgContentCellUI, Message message, ViewGroup viewGroup, int i) {
        super(2);
        this.$t = i;
        this.l2 = bgContentCellUI;
        this.l1 = message;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS333S0300000_13(TaskService taskService, List list, EventBagWrapper eventBagWrapper, int i) {
        super(2);
        this.$t = i;
        this.l2 = taskService;
        this.l1 = list;
        this.l0 = eventBagWrapper;
    }
}
