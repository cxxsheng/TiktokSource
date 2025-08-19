package kotlin.jvm.internal;

import X.AbstractC1844090xym;
import X.C1069480dpP;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1745020vOz;
import X.C1748520vUd;
import X.C1835810xlQ;
import X.C1836410xmO;
import X.C1839320xr5;
import X.C1846430y2Y;
import X.C1848800y6N;
import X.C20433414qf;
import X.InterfaceC1840010xsC;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShareActionSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanelV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class ALambdaS74S0500000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.im.service.model.IMConversation[], java.io.Serializable] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0500000_36 aLambdaS74S0500000_36, Object obj, Object obj2) {
        String string;
        boolean z;
        Integer numValueOf;
        InterfaceC1840010xsC interfaceC1840010xsC;
        AbstractC1844090xym abstractC1844090xym;
        InterfaceC1840010xsC interfaceC1840010xsC2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        Bundle extras;
        SharePackage sharePackage2;
        Bundle extras2;
        String conversationId;
        String statusMsg;
        String conversationId2;
        CheckMsgInfo checkMsgInfoLIZ;
        SharePackage sharePackage3;
        Bundle extras3;
        String string2;
        SharePackage sharePackage4;
        Bundle extras4;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        C1846430y2Y c1846430y2Y2 = ((IMSharePostscriptPanel) aLambdaS74S0500000_36.l4).b;
        String str = "";
        if (c1846430y2Y2 == null || (sharePackage4 = c1846430y2Y2.LIZJ) == null || (extras4 = sharePackage4.getExtras()) == null || (string = extras4.getString("enter_from")) == null) {
            string = "";
        }
        C1846430y2Y c1846430y2Y3 = ((IMSharePostscriptPanel) aLambdaS74S0500000_36.l4).b;
        if (c1846430y2Y3 != null && (sharePackage3 = c1846430y2Y3.LIZJ) != null && (extras3 = sharePackage3.getExtras()) != null && (string2 = extras3.getString("enter_method", "")) != null) {
            str = string2;
        }
        if (c1835810xlQ != null && c1835810xlQ.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Context context = (Context) aLambdaS74S0500000_36.l0;
            if (c1835810xlQ != null && (checkMsgInfoLIZ = c1835810xlQ.LIZ()) != null) {
                statusMsg = checkMsgInfoLIZ.getStatusMsg();
            } else {
                statusMsg = null;
            }
            ToastUtils.showToast(context, statusMsg);
            if (iMConversation != null) {
                conversationId2 = iMConversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            C1848800y6N.LJJIJ(conversationId2, "failure", str, string, null, null, null, null, null, null, null, null, null, 130048);
            ((Function0) aLambdaS74S0500000_36.l1).invoke();
        } else {
            CrashlyticsWrapper.log(((IMSharePostscriptPanel) aLambdaS74S0500000_36.l4).a, "创建群聊成功");
            Function2 function2 = (Function2) aLambdaS74S0500000_36.l2;
            if (function2 != null) {
                if (iMConversation != null) {
                    conversationId = iMConversation.getConversationId();
                } else {
                    conversationId = null;
                }
                function2.invoke(conversationId, c1835810xlQ.LJ);
            }
            if (iMConversation != null) {
                IMSharePostscriptPanel iMSharePostscriptPanel = (IMSharePostscriptPanel) aLambdaS74S0500000_36.l4;
                String conversationId3 = iMConversation.getConversationId();
                String groupTypeMob = iMConversation.getGroupTypeMob();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                if (conversationLJII != null) {
                    numValueOf = Integer.valueOf(conversationLJII.getMemberCount());
                } else {
                    numValueOf = null;
                }
                String str2 = string;
                SharePackage sharePackage5 = null;
                C1848800y6N.LJJIJ(conversationId3, "success", str, str2, null, null, groupTypeMob, String.valueOf(numValueOf), null, null, null, null, null, 130048);
                C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanel.b;
                if (c1846430y2Y4 != null && (sharePackage2 = c1846430y2Y4.LIZJ) != null && (extras2 = sharePackage2.getExtras()) != null) {
                    FragmentBundleDataDelegateKt.put(extras2, "is_with_create_group", ProfileManager.VERSION);
                }
                if (IMShareVideoSuccessMobFixExp.LIZ() && (c1846430y2Y = iMSharePostscriptPanel.b) != null && (sharePackage = c1846430y2Y.LIZJ) != null && (extras = sharePackage.getExtras()) != null) {
                    FragmentBundleDataDelegateKt.put(extras, "click_from", "create_group");
                }
                C1846430y2Y c1846430y2Y5 = iMSharePostscriptPanel.b;
                if (c1846430y2Y5 != null && c1846430y2Y5.LJIILJJIL != null && c1846430y2Y5 != null && c1846430y2Y5.LJIIJJI) {
                    Bundle bundle = new Bundle();
                    bundle.putStringArray("conversation_ids", new String[]{iMConversation.getConversationId()});
                    bundle.putString("im_share_enter_from", "video_edit_page");
                    bundle.putString("im_share_enter_method", "click_share_button");
                    EditText editText = iMSharePostscriptPanel.e;
                    String string3 = sharePackage5;
                    if (editText != null) {
                        Editable text = editText.getText();
                        string3 = sharePackage5;
                        if (text != null) {
                            string3 = text.toString();
                        }
                    }
                    bundle.putString("text_content", string3);
                    bundle.putSerializable("edit_page_share_contactS", new IMConversation[]{iMConversation});
                    bundle.putString("is_with_create_group", ProfileManager.VERSION);
                    C1846430y2Y c1846430y2Y6 = iMSharePostscriptPanel.b;
                    if (c1846430y2Y6 != null && (interfaceC1840010xsC2 = c1846430y2Y6.LJIILJJIL) != null) {
                        interfaceC1840010xsC2.LIZJ(bundle);
                    }
                    C1846430y2Y c1846430y2Y7 = iMSharePostscriptPanel.b;
                    if (c1846430y2Y7 != null && (abstractC1844090xym = c1846430y2Y7.LJIIIZ) != null) {
                        abstractC1844090xym.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(iMConversation));
                    }
                    C1846430y2Y c1846430y2Y8 = iMSharePostscriptPanel.b;
                    if (c1846430y2Y8 != null && (interfaceC1840010xsC = c1846430y2Y8.LJIILJJIL) != null) {
                        interfaceC1840010xsC.onDialogDismiss();
                    }
                } else {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    IShareAbility share = platformAbility.getShare();
                    C1846430y2Y c1846430y2Y9 = iMSharePostscriptPanel.b;
                    SharePackage sharePackage6 = sharePackage5;
                    if (c1846430y2Y9 != null) {
                        sharePackage6 = c1846430y2Y9.LIZJ;
                    }
                    Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackage6);
                    platformAbility.getFamiliarFeed().LJIIIIZZ(awemeExtractAwemeFromSharePackage, str2);
                    C1069480dpP.LIZ(1, awemeExtractAwemeFromSharePackage);
                    iMSharePostscriptPanel.L1(awemeExtractAwemeFromSharePackage, CollectionsKt__CollectionsKt.arrayListOf(iMConversation), true);
                }
            } else {
                C1848800y6N.LJJIJ(null, "failure", str, string, null, null, null, null, null, null, null, null, null, 130048);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.im.service.model.IMConversation[], java.io.Serializable] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S0500000_36 aLambdaS74S0500000_36, Object obj, Object obj2) {
        String string;
        boolean z;
        Integer numValueOf;
        InterfaceC1840010xsC interfaceC1840010xsC;
        AbstractC1844090xym abstractC1844090xym;
        InterfaceC1840010xsC interfaceC1840010xsC2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        Bundle extras;
        SharePackage sharePackage2;
        Bundle extras2;
        String conversationId;
        String statusMsg;
        String conversationId2;
        CheckMsgInfo checkMsgInfoLIZ;
        SharePackage sharePackage3;
        Bundle extras3;
        String string2;
        SharePackage sharePackage4;
        Bundle extras4;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        C1846430y2Y c1846430y2Y2 = ((IMSharePostscriptPanelV2) aLambdaS74S0500000_36.l4).b;
        String str = "";
        if (c1846430y2Y2 == null || (sharePackage4 = c1846430y2Y2.LIZJ) == null || (extras4 = sharePackage4.getExtras()) == null || (string = extras4.getString("enter_from")) == null) {
            string = "";
        }
        C1846430y2Y c1846430y2Y3 = ((IMSharePostscriptPanelV2) aLambdaS74S0500000_36.l4).b;
        if (c1846430y2Y3 != null && (sharePackage3 = c1846430y2Y3.LIZJ) != null && (extras3 = sharePackage3.getExtras()) != null && (string2 = extras3.getString("enter_method", "")) != null) {
            str = string2;
        }
        if (c1835810xlQ != null && c1835810xlQ.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Context context = (Context) aLambdaS74S0500000_36.l0;
            if (c1835810xlQ != null && (checkMsgInfoLIZ = c1835810xlQ.LIZ()) != null) {
                statusMsg = checkMsgInfoLIZ.getStatusMsg();
            } else {
                statusMsg = null;
            }
            ToastUtils.showToast(context, statusMsg);
            if (iMConversation != null) {
                conversationId2 = iMConversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            C1848800y6N.LJJIJ(conversationId2, "failure", str, string, null, null, null, null, null, null, null, null, null, 130048);
            ((Function0) aLambdaS74S0500000_36.l1).invoke();
        } else {
            CrashlyticsWrapper.log(((IMSharePostscriptPanelV2) aLambdaS74S0500000_36.l4).a, "创建群聊成功");
            Function2 function2 = (Function2) aLambdaS74S0500000_36.l2;
            if (function2 != null) {
                if (iMConversation != null) {
                    conversationId = iMConversation.getConversationId();
                } else {
                    conversationId = null;
                }
                function2.invoke(conversationId, c1835810xlQ.LJ);
            }
            if (iMConversation != null) {
                IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = (IMSharePostscriptPanelV2) aLambdaS74S0500000_36.l4;
                String conversationId3 = iMConversation.getConversationId();
                String groupTypeMob = iMConversation.getGroupTypeMob();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                if (conversationLJII != null) {
                    numValueOf = Integer.valueOf(conversationLJII.getMemberCount());
                } else {
                    numValueOf = null;
                }
                String str2 = string;
                SharePackage sharePackage5 = null;
                C1848800y6N.LJJIJ(conversationId3, "success", str, str2, null, null, groupTypeMob, String.valueOf(numValueOf), null, null, null, null, null, 130048);
                C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanelV2.b;
                if (c1846430y2Y4 != null && (sharePackage2 = c1846430y2Y4.LIZJ) != null && (extras2 = sharePackage2.getExtras()) != null) {
                    FragmentBundleDataDelegateKt.put(extras2, "is_with_create_group", ProfileManager.VERSION);
                }
                if (IMShareVideoSuccessMobFixExp.LIZ() && (c1846430y2Y = iMSharePostscriptPanelV2.b) != null && (sharePackage = c1846430y2Y.LIZJ) != null && (extras = sharePackage.getExtras()) != null) {
                    FragmentBundleDataDelegateKt.put(extras, "click_from", "create_group");
                }
                C1846430y2Y c1846430y2Y5 = iMSharePostscriptPanelV2.b;
                if (c1846430y2Y5 != null && c1846430y2Y5.LJIILJJIL != null && c1846430y2Y5 != null && c1846430y2Y5.LJIIJJI) {
                    Bundle bundle = new Bundle();
                    bundle.putStringArray("conversation_ids", new String[]{iMConversation.getConversationId()});
                    bundle.putString("im_share_enter_from", "video_edit_page");
                    bundle.putString("im_share_enter_method", "click_share_button");
                    EditText editText = iMSharePostscriptPanelV2.e;
                    String string3 = sharePackage5;
                    if (editText != null) {
                        Editable text = editText.getText();
                        string3 = sharePackage5;
                        if (text != null) {
                            string3 = text.toString();
                        }
                    }
                    bundle.putString("text_content", string3);
                    bundle.putSerializable("edit_page_share_contactS", new IMConversation[]{iMConversation});
                    bundle.putString("is_with_create_group", ProfileManager.VERSION);
                    C1846430y2Y c1846430y2Y6 = iMSharePostscriptPanelV2.b;
                    if (c1846430y2Y6 != null && (interfaceC1840010xsC2 = c1846430y2Y6.LJIILJJIL) != null) {
                        interfaceC1840010xsC2.LIZJ(bundle);
                    }
                    C1846430y2Y c1846430y2Y7 = iMSharePostscriptPanelV2.b;
                    if (c1846430y2Y7 != null && (abstractC1844090xym = c1846430y2Y7.LJIIIZ) != null) {
                        abstractC1844090xym.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(iMConversation));
                    }
                    C1846430y2Y c1846430y2Y8 = iMSharePostscriptPanelV2.b;
                    if (c1846430y2Y8 != null && (interfaceC1840010xsC = c1846430y2Y8.LJIILJJIL) != null) {
                        interfaceC1840010xsC.onDialogDismiss();
                    }
                } else {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    IShareAbility share = platformAbility.getShare();
                    C1846430y2Y c1846430y2Y9 = iMSharePostscriptPanelV2.b;
                    SharePackage sharePackage6 = sharePackage5;
                    if (c1846430y2Y9 != null) {
                        sharePackage6 = c1846430y2Y9.LIZJ;
                    }
                    Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackage6);
                    platformAbility.getFamiliarFeed().LJIIIIZZ(awemeExtractAwemeFromSharePackage, str2);
                    C1069480dpP.LIZ(1, awemeExtractAwemeFromSharePackage);
                    iMSharePostscriptPanelV2.I1(awemeExtractAwemeFromSharePackage, CollectionsKt__CollectionsKt.arrayListOf(iMConversation), true);
                }
            } else {
                C1848800y6N.LJJIJ(null, "failure", str, string, null, null, null, null, null, null, null, null, null, 130048);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0500000_36 aLambdaS74S0500000_36, Object obj, Object obj2) {
        String str;
        String str2;
        Object obj3;
        String identifier;
        String identifier2;
        String str3;
        Integer numValueOf;
        SharePackage sharePackage;
        SharePackage sharePackage2;
        SharePackage sharePackage3;
        Bundle extras;
        String str4;
        Bundle bundle;
        SharePackage sharePackage4;
        String str5;
        Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        ((CreateGroupAndShareSelectFragment) aLambdaS74S0500000_36.l4).hideRequestLoading();
        Function1 function1 = (Function1) aLambdaS74S0500000_36.l0;
        if (function1 != null) {
            function1.invoke(conversation);
        }
        String str6 = ProfileManager.VERSION;
        Bundle extras2 = null;
        if (conversation != null) {
            CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment = (CreateGroupAndShareSelectFragment) aLambdaS74S0500000_36.l4;
            List list = (List) aLambdaS74S0500000_36.l2;
            HashMap map = (HashMap) aLambdaS74S0500000_36.l1;
            String conversationId = conversation.getConversationId();
            String str7 = createGroupAndShareSelectFragment.f10851t;
            EnterRelationParams enterRelationParams = createGroupAndShareSelectFragment.k;
            if (enterRelationParams != null) {
                str4 = enterRelationParams.F;
            } else {
                str4 = null;
            }
            Boolean bool = Boolean.FALSE;
            if (!list.isEmpty()) {
                str6 = null;
            }
            C1848800y6N.LJJIJ(conversationId, "success", str7, str4, null, bool, null, str6, createGroupAndShareSelectFragment.getAwemeId(), null, null, null, map, 64512);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTitlebarRightClick callback: success start->");
            sb.append(conversation.getConversationId());
            CrashlyticsWrapper.log(4, "CreateGroupAndShareSelectFragment", StringBuilderCache.release(sb));
            IMContact iMContactLIZIZ = C1748520vUd.LIZIZ(conversation, "CreateGroupAndShareSelectFragment");
            if (iMContactLIZIZ != null) {
                C1744080vNT.LJI(iMContactLIZIZ, createGroupAndShareSelectFragment.UV().v, LinkScene.CREATE_GROUP);
                EnterRelationParams enterRelationParams2 = createGroupAndShareSelectFragment.k;
                if (enterRelationParams2 != null && enterRelationParams2.P0) {
                    InterfaceC1840010xsC interfaceC1840010xsC = createGroupAndShareSelectFragment.f10850O;
                    if (interfaceC1840010xsC != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putStringArray("conversation_ids", (String[]) IMInternalProxy.get().getShareService().LJIILL(new IMContact[]{iMContactLIZIZ}).toArray(new String[0]));
                        EnterRelationParams enterRelationParams3 = createGroupAndShareSelectFragment.k;
                        if (enterRelationParams3 != null) {
                            str5 = enterRelationParams3.E;
                        } else {
                            str5 = null;
                        }
                        bundle2.putString("im_share_enter_method", str5);
                        interfaceC1840010xsC.LIZJ(bundle2);
                    }
                } else {
                    ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(createGroupAndShareSelectFragment, iMContactLIZIZ, 148);
                    ALambdaS561S0200000_36 aLambdaS561S0200000_362 = new ALambdaS561S0200000_36(createGroupAndShareSelectFragment, iMContactLIZIZ, 149);
                    Lazy lazy = ImShareActionSettings.LIZ;
                    if (((Boolean) ImShareActionSettings.LIZ.getValue()).booleanValue()) {
                        aLambdaS561S0200000_362.invoke();
                    } else {
                        aLambdaS561S0200000_36.invoke();
                    }
                }
                EnterRelationParams enterRelationParams4 = createGroupAndShareSelectFragment.k;
                if (enterRelationParams4 != null && (bundle = enterRelationParams4.H0) != null) {
                    String string = bundle.getString("group_id");
                    if (!TextUtils.isEmpty(string)) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        platformAbility.getAwemeComment().LJIJ();
                        String string2 = bundle.getString("comment_id");
                        String string3 = bundle.getString("author_id");
                        platformAbility.getAwemeComment().LJIILIIL();
                        String string4 = bundle.getString("contain_gif");
                        platformAbility.getAwemeComment().LJJI();
                        String string5 = bundle.getString("contain_image");
                        platformAbility.getAwemeComment().LJIILLIIL();
                        String string6 = bundle.getString("contain_video");
                        platformAbility.getAwemeComment().LJJIJIIJIL();
                        String string7 = bundle.getString("contain_audio");
                        String string8 = bundle.getString("emoji_id");
                        EnterRelationParams enterRelationParams5 = createGroupAndShareSelectFragment.k;
                        if (enterRelationParams5 != null && (sharePackage4 = enterRelationParams5.b) != null) {
                            extras2 = sharePackage4.getExtras();
                        }
                        LegacyLoggerKt.LJIILIIL(string, string2, string3, string4, string5, string6, string7, string8, iMContactLIZIZ, extras2);
                    }
                }
            }
            createGroupAndShareSelectFragment.K = true;
            EventBusWrapper.post(new C1839320xr5());
            FragmentActivity activity = createGroupAndShareSelectFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment2 = (CreateGroupAndShareSelectFragment) aLambdaS74S0500000_36.l4;
            List list2 = (List) aLambdaS74S0500000_36.l2;
            HashMap map2 = (HashMap) aLambdaS74S0500000_36.l1;
            if (c1835810xlQ != null) {
                str = c1835810xlQ.LJ;
            } else {
                str = null;
            }
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, str);
            int iIntValue = -1;
            if (checkMsgInfo != null) {
                Context context = createGroupAndShareSelectFragment2.getContext();
                String statusMsg = checkMsgInfo.getStatusMsg();
                if (statusMsg == null) {
                    statusMsg = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc);
                    Intrinsics.checkNotNullExpressionValue(statusMsg, "getString(...)");
                }
                C1745020vOz.LJ(context, statusMsg);
                if (c1835810xlQ != null) {
                    Integer statusCode = checkMsgInfo.getStatusCode();
                    if (statusCode != null) {
                        iIntValue = statusCode.intValue();
                    }
                    c1835810xlQ.LJFF = iIntValue;
                }
                EnterRelationParams enterRelationParams6 = createGroupAndShareSelectFragment2.k;
                if (enterRelationParams6 != null && (sharePackage3 = enterRelationParams6.b) != null && (extras = sharePackage3.getExtras()) != null) {
                    obj3 = extras.get("function_type");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                if (Intrinsics.areEqual(obj3, "group")) {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    EnterRelationParams enterRelationParams7 = createGroupAndShareSelectFragment2.k;
                    if (enterRelationParams7 != null && (sharePackage2 = enterRelationParams7.b) != null) {
                        identifier = sharePackage2.getIdentifier();
                    } else {
                        identifier = null;
                    }
                    String strLJJJJ = ConversationExtKt.LJJJJ(c20433414qfLIZ.LJII(identifier));
                    C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
                    EnterRelationParams enterRelationParams8 = createGroupAndShareSelectFragment2.k;
                    if (enterRelationParams8 != null && (sharePackage = enterRelationParams8.b) != null) {
                        identifier2 = sharePackage.getIdentifier();
                    } else {
                        identifier2 = null;
                    }
                    EnterRelationParams enterRelationParams9 = createGroupAndShareSelectFragment2.k;
                    if (enterRelationParams9 == null || (str3 = enterRelationParams9.F) == null) {
                        str3 = "";
                    }
                    if (c1835810xlQ != null) {
                        numValueOf = Integer.valueOf(c1835810xlQ.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    Integer statusCode2 = checkMsgInfo.getStatusCode();
                    c1836410xmO.getClass();
                    C1836410xmO.LIZIZ(numValueOf, identifier2, statusCode2, strLJJJJ, str3, "private_message", "send_message_fail_create_group_fail");
                }
            } else {
                C1745020vOz.LJ(createGroupAndShareSelectFragment2.getContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc));
                if (c1835810xlQ != null) {
                    c1835810xlQ.LJFF = -1;
                }
            }
            String str8 = createGroupAndShareSelectFragment2.f10851t;
            EnterRelationParams enterRelationParams10 = createGroupAndShareSelectFragment2.k;
            if (enterRelationParams10 != null) {
                str2 = enterRelationParams10.F;
            } else {
                str2 = null;
            }
            Boolean bool2 = Boolean.FALSE;
            if (!list2.isEmpty()) {
                str6 = null;
            }
            C1848800y6N.LJJIJ(null, "failure", str8, str2, null, bool2, null, str6, createGroupAndShareSelectFragment2.getAwemeId(), null, null, null, map2, 64512);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S0500000_36(CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment, CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment2, Function1<? super Conversation, Unit> function1, CreateGroupParams createGroupParams, List<? extends IMContact> list, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l4 = createGroupAndShareSelectFragment;
        this.l0 = createGroupAndShareSelectFragment2;
        this.l3 = function1;
        this.l2 = createGroupParams;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S0500000_36(IMSharePostscriptPanelV2 iMSharePostscriptPanelV2, IMSharePostscriptPanelV2 iMSharePostscriptPanelV22, Context context, Function0<Unit> function0, Function2<? super String, ? super String, Unit> function2, CreateGroupParams createGroupParams) {
        super(2);
        this.$t = createGroupParams;
        this.l4 = iMSharePostscriptPanelV2;
        this.l0 = iMSharePostscriptPanelV22;
        this.l1 = context;
        this.l2 = function0;
        this.l3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S0500000_36(IMSharePostscriptPanel iMSharePostscriptPanel, IMSharePostscriptPanel iMSharePostscriptPanel2, Context context, Function0<Unit> function0, Function2<? super String, ? super String, Unit> function2, CreateGroupParams createGroupParams) {
        super(2);
        this.$t = createGroupParams;
        this.l4 = iMSharePostscriptPanel;
        this.l0 = iMSharePostscriptPanel2;
        this.l1 = context;
        this.l2 = function0;
        this.l3 = function2;
    }
}
