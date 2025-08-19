package com.ss.android.ugc.aweme.search.ai.specificbiz.utils;

import X.C1200500hEj;
import X.C1205110hMA;
import X.C1205130hMC;
import X.C897600Z3b;
import X.C898510Z6o;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1204910hLq;
import X.InterfaceC1205150hME;
import X.InterfaceC1205170hMG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS151S1100000_26;
import kotlin.jvm.internal.ALambdaS47S0210000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS91S0110000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class SearchAiKeepLiveStructGenerate extends C1205130hMC {
    public static final SearchAiKeepLiveStructGenerate LIZIZ = new SearchAiKeepLiveStructGenerate();

    public static InterceptResult LJI(AiCardClientDataHolder dataHolder, AiStreamCommand command, boolean z) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(command, "command");
        for (InterfaceC1204910hLq interfaceC1204910hLq : dataHolder.LIZJ()) {
            if (!z || interfaceC1204910hLq.LIZ()) {
                InterceptResult interceptResultLIZLLL = interfaceC1204910hLq.LIZLLL(command);
                if (interceptResultLIZLLL != InterceptResult.PassThrough) {
                    return interceptResultLIZLLL;
                }
            }
        }
        return InterceptResult.PassThrough;
    }

    public static InterceptResult LJII(AiCardClientDataHolder dataHolder, AiStreamCommand command, boolean z) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(command, "command");
        for (InterfaceC1204910hLq interfaceC1204910hLq : dataHolder.LIZJ()) {
            if (!z || interfaceC1204910hLq.LIZ()) {
                InterceptResult interceptResultLJFF = interfaceC1204910hLq.LJFF(command);
                if (interceptResultLJFF != InterceptResult.PassThrough) {
                    return interceptResultLJFF;
                }
            }
        }
        return InterceptResult.PassThrough;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(AiStreamCommand command, AiCardClientDataHolder dataHolder, Function1 function1) {
        String id;
        JsonObject display;
        String strLIZJ;
        InterfaceC1205150hME interfaceC1205150hME;
        BusinessDataItem businessDataItem;
        RenderInfoItem renderInfoItem;
        String id2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        AiStreamCommandArgs args = command.getArgs();
        if (args != null && (id = args.getId()) != null && (display = command.getDisplay()) != null && display.size() != 0) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FeedStructModel feedStructModel = dataHolder.i;
            if (feedStructModel != null) {
                feedStructModel.traverseLeafNode(new ALambdaS137S1100000_12(id, (String) objectRef, (Ref.ObjectRef<FeedStructModel>) 77));
            }
            Object data = null;
            if (objectRef.element == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleCommand: cardToAppend not found ");
                sb.append(command.getCmd());
                sb.append(", id=");
                AiStreamCommandArgs args2 = command.getArgs();
                if (args2 != null) {
                    id2 = args2.getId();
                } else {
                    id2 = null;
                }
                sb.append(id2);
                sb.append(" token=");
                sb.append(dataHolder.a);
                sb.append(" holder=");
                sb.append(dataHolder.hashCode());
                sb.append("  ori=");
                FeedStructModel feedStructModel2 = dataHolder.i;
                if (feedStructModel2 != null) {
                    numValueOf = Integer.valueOf(feedStructModel2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1200500hEj.LJ("KeepLiveStructGenerate", StringBuilderCache.release(sb), null);
            }
            FeedStructModel feedStructModel3 = (FeedStructModel) objectRef.element;
            if (feedStructModel3 != null && (renderInfoItem = feedStructModel3.getRenderInfoItem()) != null) {
                strLIZJ = renderInfoItem.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, "0")) {
                FeedStructModel feedStructModel4 = (FeedStructModel) objectRef.element;
                if (feedStructModel4 != null && (businessDataItem = feedStructModel4.getBusinessDataItem()) != null) {
                    data = businessDataItem.getData();
                }
                if ((data instanceof InterfaceC1205150hME) && (interfaceC1205150hME = (InterfaceC1205150hME) data) != null) {
                    interfaceC1205150hME.LIZ(command.getDisplayMsg());
                }
                if (dataHolder.LJII().getTs_client_send_first_word() == 0 && AnswerUtilsKt.LIZ(display, false)) {
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                    dataHolder.LJII().setTs_client_send_first_word(System.currentTimeMillis());
                    return;
                }
                return;
            }
            List list = (List) C1205110hMA.LIZ(dataHolder.LJIIIIZZ(), id, AFLambdaS300S0000000_4.get$arr$(869));
            String displayStr = command.getDisplayStr();
            if (displayStr == null) {
                displayStr = "";
            }
            list.add(displayStr);
            if (dataHolder.LJII().getTs_client_send_first_word() != 0 || !AnswerUtilsKt.LIZ(display, false)) {
                return;
            }
            dataHolder.LJII().setTs_client_send_first_word(System.currentTimeMillis());
        }
    }

    public static void LJIIJ(FeedStructModel feedStructModel, InterfaceC1203340hJJ interfaceC1203340hJJ, C897600Z3b c897600Z3b, boolean z) {
        if (feedStructModel != null) {
            feedStructModel.traverseLeafNode(new ALambdaS47S0210000_21(c897600Z3b, z, interfaceC1203340hJJ, 1));
        }
    }

    public static void LJIIIIZZ(FeedStructModel feedStructModel, InterfaceC1203340hJJ interfaceC1203340hJJ, C897600Z3b c897600Z3b, boolean z, boolean z2) {
        if (feedStructModel == null) {
            return;
        }
        FeedStructModel feedStructModelM1036getParent = feedStructModel;
        while (!AnswerUtilsKt.LJII(feedStructModelM1036getParent)) {
            feedStructModelM1036getParent = feedStructModelM1036getParent.m1036getParent();
            if (feedStructModelM1036getParent == null) {
                if (z2) {
                    LJIIJ(feedStructModel, interfaceC1203340hJJ, c897600Z3b, z);
                    return;
                } else {
                    feedStructModel.traverseLeafNode(new ALambdaS91S0110000_21(z, interfaceC1203340hJJ, 0));
                    return;
                }
            }
        }
        SearchAiDataUtil.LIZJ(feedStructModelM1036getParent, c897600Z3b);
        if (z && interfaceC1203340hJJ != null) {
            feedStructModelM1036getParent.traverseLeafNode(new ALambdaS905S0100000_21(interfaceC1203340hJJ, 165));
        }
    }

    public final boolean LJFF(AiStreamCommand aiStreamCommand, AiCardClientDataHolder aiCardClientDataHolder, C898510Z6o c898510Z6o, InterfaceC1203340hJJ interfaceC1203340hJJ, C897600Z3b c897600Z3b, boolean z) {
        String id;
        InterceptResult interceptResult;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOrPendingCmd: ");
        sb.append(aiStreamCommand.getCmd());
        sb.append(", id=");
        AiStreamCommandArgs args = aiStreamCommand.getArgs();
        String parentId = null;
        if (args != null) {
            id = args.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", parentId=");
        AiStreamCommandArgs args2 = aiStreamCommand.getArgs();
        if (args2 != null) {
            parentId = args2.getParentId();
        }
        sb.append(parentId);
        C1200500hEj.LIZIZ("KeepLiveStructGenerate", StringBuilderCache.release(sb));
        InterceptResult interceptResultLJII = LJII(aiCardClientDataHolder, aiStreamCommand, true);
        InterceptResult interceptResult2 = InterceptResult.Drop;
        if (interceptResultLJII == interceptResult2 || interceptResultLJII == (interceptResult = InterceptResult.Intercepted)) {
            return true;
        }
        InterceptResult interceptResult3 = InterceptResult.Pending;
        if (interceptResultLJII == interceptResult3) {
            return false;
        }
        InterceptResult interceptResultLJI = LJI(aiCardClientDataHolder, aiStreamCommand, true);
        if (interceptResultLJI == interceptResult2 || interceptResultLJI == interceptResult) {
            return true;
        }
        if (interceptResultLJI == interceptResult3) {
            return false;
        }
        LJ(aiStreamCommand, aiCardClientDataHolder, c898510Z6o, interfaceC1203340hJJ, c897600Z3b, z);
        return true;
    }

    public final void LIZJ(AiStreamCommand command, AiCardClientDataHolder aiCardClientDataHolder, C898510Z6o c898510Z6o, InterfaceC1203340hJJ interfaceC1203340hJJ, C897600Z3b c897600Z3b, boolean z) {
        String id;
        FeedStructModel feedStructModelM1036getParent;
        String str;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        FeedStructModel feedStructModel;
        FeedModel feedModel;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ2;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ3;
        FeedStructModel anchor;
        Intrinsics.checkNotNullParameter(command, "command");
        AiStreamCommandArgs args = command.getArgs();
        Boolean boolValueOf = null;
        if (args != null && (id = args.getId()) != null) {
            if (c898510Z6o != null && (flatFeedModelToListHelperLJIIIIZZ3 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o)) != null && (anchor = flatFeedModelToListHelperLJIIIIZZ3.LJ(id).getAnchor()) != null) {
                feedStructModelM1036getParent = anchor.m1036getParent();
            } else {
                feedStructModelM1036getParent = null;
            }
            if (aiCardClientDataHolder != null && (feedStructModel = aiCardClientDataHolder.i) != null && (feedModel = feedStructModel.getFeedModel()) != null && (flatFeedModelToListHelperLJIIIIZZ2 = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel)) != null) {
                NodeEditTransaction nodeEditTransactionLJ = flatFeedModelToListHelperLJIIIIZZ2.LJ(id);
                if (nodeEditTransactionLJ.getAnchor() != null) {
                    nodeEditTransactionLJ.remove();
                }
            }
            if (c898510Z6o != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o)) != null) {
                boolValueOf = Boolean.valueOf(flatFeedModelToListHelperLJIIIIZZ.LJ(id).remove());
            }
            LJIIIIZZ(feedStructModelM1036getParent, interfaceC1203340hJJ, c897600Z3b, z, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyRemoveCMD: remove card ");
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str = "done";
            } else {
                str = "failed";
            }
            sb.append(str);
            sb.append(", targetId: ");
            sb.append(id);
            C1200500hEj.LIZ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2 A[PHI: r6 r10
      0x00a2: PHI (r6v2 com.ss.ugc.android.cachalot.core.model.FeedStructModel) = 
      (r6v0 com.ss.ugc.android.cachalot.core.model.FeedStructModel)
      (r6v4 com.ss.ugc.android.cachalot.core.model.FeedStructModel)
     binds: [B:44:0x00a0, B:106:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r10v4 com.ss.ugc.android.cachalot.core.model.NodeEditTransaction) = 
      (r10v1 com.ss.ugc.android.cachalot.core.model.NodeEditTransaction)
      (r10v5 com.ss.ugc.android.cachalot.core.model.NodeEditTransaction)
     binds: [B:44:0x00a0, B:106:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand r12, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r13, X.C898510Z6o r14, X.InterfaceC1203340hJJ r15, X.C897600Z3b r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate.LIZLLL(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, X.0Z6o, X.0hJJ, X.0Z3b, boolean):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJ(AiStreamCommand data, AiCardClientDataHolder aiCardClientDataHolder, C898510Z6o c898510Z6o, InterfaceC1203340hJJ interfaceC1203340hJJ, C897600Z3b c897600Z3b, boolean z) {
        String id;
        String id2;
        JsonObject display;
        AiQueryBubbleInfo bubbleInfo;
        BusinessDataItem businessDataItem;
        String replaceId;
        FeedStructModel struct;
        String id3;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC1205170hMG> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJI(data);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handleOrPendingCmd: cmd=");
        sb.append(data.getCmd());
        sb.append("  id=");
        AiStreamCommandArgs args = data.getArgs();
        Object data2 = null;
        String replaceId2 = null;
        String replaceId3 = null;
        data2 = null;
        if (args != null) {
            id = args.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append("  token=");
        sb.append(data.getDataToken());
        StringBuilderCache.release(sb);
        String cmd = data.getCmd();
        if (cmd == null) {
            return;
        }
        switch (cmd.hashCode()) {
            case -1850743644:
                if (cmd.equals("Remove")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleCommand:beforeApplyRemoveCmd:id=");
                    AiStreamCommandArgs args2 = data.getArgs();
                    if (args2 != null) {
                        replaceId2 = args2.getReplaceId();
                    }
                    sb2.append(replaceId2);
                    StringBuilderCache.release(sb2);
                    AiStreamCommandArgs args3 = data.getArgs();
                    if (args3 != null && (id3 = args3.getId()) != null) {
                        LIZIZ.getClass();
                        FeedStructModel feedStructModel = aiCardClientDataHolder.h;
                        if (feedStructModel != null) {
                            feedStructModel.traverseLeafNode(new ALambdaS151S1100000_26(id3, aiCardClientDataHolder, 10));
                        }
                    }
                    LIZJ(data, aiCardClientDataHolder, c898510Z6o, interfaceC1203340hJJ, c897600Z3b, z);
                    break;
                }
                break;
            case -1535817068:
                if (cmd.equals("Replace")) {
                    C898510Z6o containerInfo = data.getContainerInfo();
                    if (containerInfo != null && (struct = containerInfo.getStruct()) != null) {
                        struct.traverseLeafNode(new ALambdaS910S0100000_26(aiCardClientDataHolder, 378));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("  beforeApplyReplaceCmd id=");
                    AiStreamCommandArgs args4 = data.getArgs();
                    if (args4 != null) {
                        replaceId3 = args4.getReplaceId();
                    }
                    sb3.append(replaceId3);
                    StringBuilderCache.release(sb3);
                    AiStreamCommandArgs args5 = data.getArgs();
                    if (args5 != null && (replaceId = args5.getReplaceId()) != null) {
                        LIZIZ.getClass();
                        FeedStructModel feedStructModel2 = aiCardClientDataHolder.h;
                        if (feedStructModel2 != null) {
                            feedStructModel2.traverseLeafNode(new ALambdaS151S1100000_26(replaceId, aiCardClientDataHolder, 10));
                        }
                    }
                    LIZLLL(data, aiCardClientDataHolder, c898510Z6o, interfaceC1203340hJJ, c897600Z3b, z);
                    c898510Z6o.getFlatList();
                    break;
                }
                break;
            case -785620816:
                if (cmd.equals("NewCard")) {
                    LIZIZ(data, aiCardClientDataHolder, c898510Z6o, interfaceC1203340hJJ, c897600Z3b, z, null);
                    c898510Z6o.getFlatList();
                    break;
                }
                break;
            case -231186002:
                if (cmd.equals("AppendQuery") && data.getAppendQueryInfo() != null) {
                    FeedStructModel feedStructModel3 = aiCardClientDataHolder.f;
                    if (feedStructModel3 != null && (businessDataItem = feedStructModel3.getBusinessDataItem()) != null) {
                        data2 = businessDataItem.getData();
                    }
                    if ((data2 instanceof SearchAiQueryData) && (bubbleInfo = ((SearchAiQueryData) data2).getBubbleInfo()) != null) {
                        bubbleInfo.setAppendQueryInfo(data.getAppendQueryInfo());
                        break;
                    }
                }
                break;
            case 1967766330:
                if (cmd.equals("Append")) {
                    c898510Z6o.getFlatList();
                    LIZ(data, aiCardClientDataHolder, null);
                    AiStreamCommandArgs args6 = data.getArgs();
                    if (args6 != null && (id2 = args6.getId()) != null && (display = data.getDisplay()) != null && display.size() != 0) {
                        Boolean bool = aiCardClientDataHolder.LIZLLL().get(id2);
                        Boolean bool2 = Boolean.TRUE;
                        if (!Intrinsics.areEqual(bool, bool2) && AnswerUtilsKt.LIZ(data.getDisplay(), false)) {
                            aiCardClientDataHolder.LIZLLL().put(id2, bool2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand r17, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r18, X.C898510Z6o r19, X.InterfaceC1203340hJJ r20, X.C897600Z3b r21, boolean r22, kotlin.jvm.functions.Function1<? super X.C898510Z6o, kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate.LIZIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, X.0Z6o, X.0hJJ, X.0Z3b, boolean, kotlin.jvm.functions.Function1):void");
    }
}
