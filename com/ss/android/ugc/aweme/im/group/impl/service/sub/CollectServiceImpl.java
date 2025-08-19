package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C0FF8;
import X.C0L1D;
import X.C1505805oD;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1833720xi3;
import X.C1838840xqJ;
import X.C1866710yZG;
import X.C405460FoL;
import X.C531960Kmt;
import X.C552400Lel;
import X.C552440Lep;
import X.C556920Lm3;
import X.C556930Lm4;
import X.C559090LpY;
import X.C817760Vvn;
import X.InterfaceC559180Lph;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.ReportEventModel;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.GroupCollectConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.IMGroupCollectExp;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.ImMediaDetailReportOpen;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS86S2100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class CollectServiceImpl implements InterfaceC559180Lph {
    public static final CollectServiceImpl LIZ = new CollectServiceImpl();

    @Override // X.InterfaceC559180Lph
    public final boolean LJI() {
        if (((Number) ImMediaDetailReportOpen.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC559180Lph
    public final boolean LIZIZ(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("a:msg_friend_album_status");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // X.InterfaceC559180Lph
    public final boolean LJII(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && GroupOwnerABConstantsKt.LIZ(conversationLJII)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC559180Lph
    public final boolean LJIIIIZZ(Long l) {
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(l);
        if (conversationLJI != null && GroupOwnerABConstantsKt.LIZ(conversationLJI)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC559180Lph
    public final void LIZ(Message message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 150) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            long conversationShortId = message.getConversationShortId();
            String strLIZJ = C552440Lep.LIZJ(message);
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            LJIIJJI(conversationShortId, str);
            return;
        }
        long conversationShortId2 = message.getConversationShortId();
        String strLIZJ2 = C552440Lep.LIZJ(message);
        if (strLIZJ2 != null) {
            str = strLIZJ2;
        }
        LJ(conversationShortId2, str);
    }

    public static List LJIILJJIL(String str) {
        String str2;
        Map<String, String> ext;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return null;
        }
        List<Integer> listLIZ = C552440Lep.LIZ(conversationLJII);
        if (listLIZ != null) {
            return listLIZ;
        }
        GroupChatFeatureConf groupChatFeatureConfLIZJ = C1833720xi3.LIZJ(ConversationExtKt.LJJLIIJ(conversationLJII), "71");
        if (groupChatFeatureConfLIZJ != null && (ext = groupChatFeatureConfLIZJ.getExt()) != null) {
            str2 = ext.get("default_album_edit_value");
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            return (List) GsonUtil.LJIIIIZZ(str2, new C405460FoL().getType());
        }
        if (ConversationExtKt.LLILZ(conversationLJII)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())});
        }
        if (!ConversationExtKt.LLJJ(conversationLJII)) {
            return null;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue()), Integer.valueOf(GroupRole.ORDINARY.getValue())});
    }

    @Override // X.InterfaceC559180Lph
    public final void LJFF(Message message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 150) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (C0L1D.LJI(message)) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file collect fail since msg: ");
                sb.append(message.getMsgId());
                sb.append(" is expired");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113fc2, 0, 12);
                return;
            }
            if (C0L1D.LJFF(message)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_COLLECT;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file collect fail since msg: ");
                sb2.append(message.getMsgId());
                sb2.append(" is banned");
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113fb4, 0, 12);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CollectServiceImpl$collectMessage$1(message, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0182, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(X.C0FQE.LIZ(), java.lang.String.valueOf(r10.getSender())) == false) goto L78;
     */
    @Override // X.InterfaceC559180Lph
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bd.im.model.group.collect.CollectState LJIIL(com.bytedance.im.core.model.Message r10) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl.LJIIL(com.bytedance.im.core.model.Message):com.bd.im.model.group.collect.CollectState");
    }

    @Override // X.InterfaceC559180Lph
    public final void LJ(long j, String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CollectServiceImpl$unCollectPhotoOrVideo$1(j, mediaId, null), 3, null);
    }

    @Override // X.InterfaceC559180Lph
    public final void LJIIJJI(long j, String fileId) {
        Intrinsics.checkNotNullParameter(fileId, "fileId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CollectServiceImpl$unCollectFile$1(j, fileId, null), 3, null);
    }

    @Override // X.InterfaceC559180Lph
    public final boolean LIZJ(Message message, String str) {
        Conversation conversationLJII;
        if (str == null || message == null || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null || !GroupOwnerABConstantsKt.LIZ(conversationLJII)) {
            return false;
        }
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        if (((Number) C531960Kmt.LIZ.LIZIZ(conversationLJII.getConversationId(), GroupOwnerABConstantsKt.LJIIZILJ)).intValue() != 2 || !ChatContentListFragment.l.contains(Integer.valueOf(message.getMsgType()))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC559180Lph
    public final boolean LJIIIZ(Message message, String str) {
        Conversation conversationLJII;
        if (str == null || message == null || !ChatContentListFragment.l.contains(Integer.valueOf(message.getMsgType())) || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null || LIZJ(message, str)) {
            return false;
        }
        if (GroupOwnerABConstantsKt.LIZ(conversationLJII)) {
            C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
            if (((Number) C531960Kmt.LIZ.LIZIZ(conversationLJII.getConversationId(), GroupOwnerABConstantsKt.LJIIZILJ)).intValue() == 1) {
                return true;
            }
        }
        Integer previewMediaStyle = ((GroupCollectConfig) IMGroupCollectExp.LIZIZ.getValue()).getPreviewMediaStyle();
        if (previewMediaStyle == null || previewMediaStyle.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC559180Lph
    public final void LJIILIIL(Context context, final C556930Lm4 struct) {
        final String conversationId;
        final String str;
        boolean z;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (context != null && (context instanceof FragmentActivity)) {
            final FragmentActivity fragmentActivity = (FragmentActivity) context;
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(struct.LIZIZ()));
            if (conversationLJI == null || (conversationId = conversationLJI.getConversationId()) == null) {
                conversationId = "";
            }
            if (struct.LJIIJJI()) {
                str = "pic";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            C559090LpY c559090LpYLJIIIIZZ = struct.LJIIIIZZ();
            if (c559090LpYLJIIIIZZ != null && c559090LpYLJIIIIZZ.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                duxActionSheetBuilder.addAction(C817760Vvn.LJFF(R.string.__res_0x7f114884), null, new ALambdaS86S2100000_13(struct, conversationId, str, 0));
            }
            duxActionSheetBuilder.addAction(C817760Vvn.LJFF(R.string.__res_0x7f114aaa), null, new ALambdaS86S2100000_13(struct, conversationId, str, 1));
            if (((Number) ImMediaDetailReportOpen.LIZ.getValue()).intValue() == 1) {
                duxActionSheetBuilder.addAction(C817760Vvn.LJFF(R.string.__res_0x7f11489e), null, new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$showPicMoreOperateBottomDialog$actionSheet$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                        long jLIZIZ;
                        Intrinsics.checkNotNullParameter(view, "<unused var>");
                        Intrinsics.checkNotNullParameter(dialogFragment, "<unused var>");
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        C556930Lm4 c556930Lm4 = struct;
                        c556930Lm4.getClass();
                        Conversation conversationLJI2 = C1723450uqC.LIZ().LJI(Long.valueOf(c556930Lm4.LIZIZ()));
                        if (conversationLJI2 != null) {
                            if (conversationLJI2.isGroupChat()) {
                                C556920Lm3 c556920Lm3LJFF = c556930Lm4.LJFF();
                                if (c556920Lm3LJFF != null) {
                                    jLIZIZ = c556920Lm3LJFF.LIZIZ();
                                } else {
                                    jLIZIZ = 0;
                                }
                                ConversationExtKt.LLJL(conversationLJI2, fragmentActivity2, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLIZIZ)), GsonUtil.LJIIJJI(new ReportEventModel("")), "media_detail_popup");
                            } else {
                                C0FF8 c0ff8 = new C0FF8();
                                c0ff8.LIZ.LIZ = String.valueOf(c556930Lm4.LIZLLL());
                                c0ff8.LIZ.LJ = "CollectServiceImpl#conversationReport";
                                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS236S0300000_13(conversationLJI2, fragmentActivity2, c556930Lm4, 21));
                            }
                        }
                        C552400Lel.LIZJ(conversationId, "report", str);
                        return Unit.INSTANCE;
                    }
                });
            }
            duxActionSheetBuilder.build().show(fragmentActivity.getSupportFragmentManager(), "");
            C552400Lel.LIZJ(conversationId, "more", str);
        }
    }

    @Override // X.InterfaceC559180Lph
    public final void LIZLLL(FragmentActivity context, String cid, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1505805oD.LIZ(context, 0, cid, enterFrom, "click_to_chat_content_btn", str);
    }

    @Override // X.InterfaceC559180Lph
    public final void LJIIJ(String conversationId, String enterFrom, String btnName, String contentType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId));
        mapLJJJJLI.put("enter_from", enterFrom);
        mapLJJJJLI.put("enter_method", "");
        mapLJJJJLI.put("button_name", btnName);
        mapLJJJJLI.put("content_type", contentType);
        C1866710yZG.LJFF("chat_video_play_page_btn_click", mapLJJJJLI);
    }
}
