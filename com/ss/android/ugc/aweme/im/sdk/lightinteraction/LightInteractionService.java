package com.ss.android.ugc.aweme.im.sdk.lightinteraction;

import X.C1382170lxk;
import X.C1723450uqC;
import X.C1730100v0v;
import X.C1734970v8m;
import X.C1734980v8n;
import X.C1734990v8o;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1735120v91;
import X.C1735140v93;
import X.C1737240vCR;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1754140vdh;
import X.C1754270vdu;
import X.C1754620veT;
import X.C2348771Gq8;
import X.C559630LqQ;
import X.C965080b71;
import X.InterfaceC19389010mb;
import X.InterfaceC2348781Gq9;
import Y.ACallableS421S0100000_34;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightInteractiveEmojiSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.EntryLightInteractionListConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMResourceOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ImLightInteractionEnabledExperiment;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LightInteractionService implements ILightInteractionService {
    public static final C1734990v8o LIZJ;
    public static final LightInteractionService$sendTimeMap$1 LJFF;
    public static final LightInteractionService LIZIZ = new LightInteractionService();
    public static final Map<String, Set<String>> LIZLLL = new LinkedHashMap();
    public static final Map<String, Pair<EntryLightInteractionConf, Long>> LJ = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0v8o] */
    static {
        PlatformAbility.LIZIZ.getAccount().LJIJJ(new InterfaceC19389010mb() { // from class: X.0v8x
            @Override // X.InterfaceC19389010mb
            public final String getListenerTag() {
                return "LightInteractionService";
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserInfoUpdate(User user, User p1) {
                Intrinsics.checkNotNullParameter(p1, "p1");
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogin(User user) {
                IMLog.i("clearData");
                ((LinkedHashMap) LightInteractionService.LJ).clear();
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogout(User p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                IMLog.i("clearData");
                ((LinkedHashMap) LightInteractionService.LJ).clear();
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserSwitched(User p0, User p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                IMLog.i("clearData");
                ((LinkedHashMap) LightInteractionService.LJ).clear();
            }
        });
        LIZJ = new Object() { // from class: X.0v8o
        };
        LJFF = new LightInteractionService$sendTimeMap$1();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final IBusinessData LJI(IMUser iMUser) {
        return C1754270vdu.LIZIZ().LJLIIL(iMUser, "virtual_image_interaction");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final String LIZIZ(EntryLightInteractionConf entryLightInteractionConf) {
        String name;
        String strLIZIZ;
        if (entryLightInteractionConf != null) {
            name = entryLightInteractionConf.getName();
        } else {
            name = null;
        }
        BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(name, false, null, 6);
        if (baseInteractionMessageConfLIZIZ == null || (strLIZIZ = baseInteractionMessageConfLIZIZ.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final String LJFF(EntryLightInteractionConf entryLightInteractionConf) {
        String name;
        String strLJIILL;
        if (entryLightInteractionConf != null) {
            name = entryLightInteractionConf.getName();
        } else {
            name = null;
        }
        BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(name, false, null, 6);
        if (baseInteractionMessageConfLIZIZ == null || (strLJIILL = baseInteractionMessageConfLIZIZ.LJIILL()) == null) {
            return "";
        }
        return strLJIILL;
    }

    public static boolean LJIILJJIL(Message msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!((Boolean) ImLightInteractionEnabledExperiment.LIZ.getValue()).booleanValue() || (str = msg.getExt().get("a:light_interaction")) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(Map map) {
        String str;
        String str2 = null;
        if (map != null) {
            str = (String) map.get("a:light_interaction");
        } else {
            str = null;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(str)) {
            if (map != null) {
                str2 = (String) map.get("a:light_interaction_mob");
            }
            if (!IMExtensionsKt.isNonNullOrEmpty(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJIILLIIL(C1735050v8u param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (IMExtensionsKt.isNonNullOrEmpty(param.LIZIZ)) {
            C1744080vNT.LIZ(param, param.LIZIZ, LinkScene.LIGHT_INTERACT_SERVICE);
        } else if (IMExtensionsKt.isNonNullOrEmpty(param.LIZ)) {
            C1744080vNT.LIZ(param, C1754620veT.LIZJ(param.LIZ), LinkScene.LIGHT_INTERACT_SERVICE);
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
        LJIIZILJ(contextLIZJ, C1735120v91.LIZIZ(param.LIZJ, false, null, 6), false, param);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1735050v8u r14) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZJ(X.0v8u):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final boolean LIZLLL(String str, String str2) {
        if (C1735120v91.LIZIZ(str, false, str2, 2) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final EntryLightInteractionConf LJIIIIZZ(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        return LIZ(source, str, null, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final CharSequence LJIIIZ(EntryLightInteractionConf entryLightInteractionConf, int i) {
        String strLJFF;
        if (entryLightInteractionConf != null && (strLJFF = entryLightInteractionConf.LJFF()) != null && strLJFF.length() != 0) {
            CharSequence charSequenceConvertToEmojiSpan = EmojiViewHelper.convertToEmojiSpan(C1740710vI2.LIZJ(), strLJFF, i);
            Intrinsics.checkNotNullExpressionValue(charSequenceConvertToEmojiSpan, "convertToEmojiSpan(...)");
            return charSequenceConvertToEmojiSpan;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final boolean LJII(String scene, String str) {
        Set set;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(scene) || TextUtils.isEmpty(str) || (set = (Set) ((LinkedHashMap) LIZLLL).get(scene)) == null) {
            return false;
        }
        return CollectionsKt___CollectionsKt.contains(set, str);
    }

    public static C1734980v8n LJIILIIL(String str, Map map) {
        CharSequence charSequence;
        if (map != null && ((Boolean) ImLightInteractionEnabledExperiment.LIZ.getValue()).booleanValue() && !C1754140vdh.LIZJ(str) && (charSequence = (CharSequence) map.get("a:light_interaction")) != null && charSequence.length() != 0) {
            try {
                return (C1734980v8n) GsonUtil.LJ(C1734980v8n.class, (String) map.get("a:light_interaction"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.lig9", "gmsext1ligint8", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                IMLog.e("getMsgExtLightInterAction", e);
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final void LJ(String scene, String str, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!TextUtils.isEmpty(scene) && str != null) {
            Map<String, Set<String>> map = LIZLLL;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(scene) == null) {
                map.put(scene, new LinkedHashSet());
            }
            Set set = (Set) linkedHashMap.get(scene);
            if (set != null) {
                set.add(str);
            }
            if (z) {
                EventBusWrapper.post(new C1735140v93(scene, str));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(java.lang.Boolean r4, java.lang.String r5, com.bytedance.im.core.model.Message r6) {
        /*
            r1 = 1
            if (r6 == 0) goto L1c
            boolean r0 = r6.isRecalled()
            if (r0 != r1) goto Lf
            r0 = 1
        La:
            r3 = 0
            if (r0 != 0) goto L17
            if (r6 == 0) goto L13
        Lf:
            java.util.Map r3 = r6.getExt()
        L13:
            X.0v8n r3 = LJIILIIL(r5, r3)
        L17:
            java.lang.String r2 = ""
            if (r3 != 0) goto L1e
            return r2
        L1c:
            r0 = 0
            goto La
        L1e:
            if (r4 != 0) goto L25
            java.lang.String r0 = r3.LIZ()
            return r0
        L25:
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L36
            int r0 = r3.LIZIZ()
            if (r0 != r1) goto L36
            java.lang.String r0 = r3.LIZ()
            return r0
        L36:
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto L48
            int r1 = r3.LIZIZ()
            r0 = 2
            if (r1 != r0) goto L48
            java.lang.String r0 = r3.LIZ()
            return r0
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LJIIJJI(java.lang.Boolean, java.lang.String, com.bytedance.im.core.model.Message):java.lang.String");
    }

    public static void LJIIZILJ(Context context, final BaseInteractionMessageConf baseInteractionMessageConf, final boolean z, final C1735050v8u c1735050v8u) {
        if (baseInteractionMessageConf == null) {
            return;
        }
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0v8l
            /* JADX WARN: Can't wrap try/catch for region: R(40:0|2|(1:4)(1:16)|5|(1:7)(1:15)|8|(2:10|(2:12|(1:14)(4:105|(1:107)(1:130)|108|(34:110|(7:112|(1:114)(1:129)|115|(1:117)|118|(1:120)|121)|122|(1:128)(1:126)|127|245|131|(1:133)(1:134)|135|(1:139)|140|(4:142|(1:144)(1:154)|145|(1:147))|148|(3:150|(2:153|151)|247)|155|(1:157)(1:243)|158|(1:160)(1:242)|161|(1:163)(1:241)|164|(3:166|(1:170)|171)|172|(3:174|(1:176)|177)(2:238|(1:240))|178|(1:182)|183|(5:185|(1:189)|190|(1:194)|195)|196|(1:198)(1:237)|199|(2:205|(1:207))|208|(2:210|(2:212|213)(2:214|(2:216|217)(2:218|(2:224|(2:226|227)(1:(2:229|230)(2:231|(1:250)(2:235|236))))(2:222|223))))(1:248))(1:244)))(1:103))(3:17|(1:19)(1:22)|(1:21)(41:23|(26:25|(0)|28|(1:30)|31|(1:33)|34|(1:101)(1:38)|39|(4:41|(1:99)(1:45)|46|(1:48)(1:98))(1:100)|49|(9:55|(1:57)|58|(1:60)|61|(1:63)(1:97)|64|(1:66)(1:96)|67)|68|(1:70)(1:95)|71|(1:73)(1:94)|74|(1:76)(1:93)|77|(1:79)(1:92)|80|(1:82)(1:91)|83|(1:85)|86|(2:88|(1:90)))(1:102)|27|28|(0)|31|(0)|34|(20:36|101|39|(0)(0)|49|(11:51|53|55|(0)|58|(0)|61|(0)(0)|64|(0)(0)|67)|68|(0)(0)|71|(0)(0)|74|(0)(0)|77|(0)(0)|80|(0)(0)|83|(0)|86|(0))(0)|122|(2:124|128)(0)|127|245|131|(0)(0)|135|(0)|140|(0)|148|(0)|155|(0)(0)|158|(0)(0)|161|(0)(0)|164|(0)|172|(0)(0)|178|(2:180|182)|183|(0)|196|(0)(0)|199|(4:201|203|205|(0))|208|(0)(0)))|104|122|(0)(0)|127|245|131|(0)(0)|135|(0)|140|(0)|148|(0)|155|(0)(0)|158|(0)(0)|161|(0)(0)|164|(0)|172|(0)(0)|178|(0)|183|(0)|196|(0)(0)|199|(0)|208|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:136:0x0257, code lost:
            
                r13 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:137:0x0258, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, "c.s.a.u.aw.i.sd.lig2.LightInteractionService$sendMsg$1", "senms", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C559630LqQ.LJI(r13, false, false, 14);
                r1 = "";
             */
            /* JADX WARN: Removed duplicated region for block: B:100:0x018f  */
            /* JADX WARN: Removed duplicated region for block: B:101:0x0192  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x022b  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0233  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x024c  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x024e  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x026b  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x027d  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x029d  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x02ca  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x02d0  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x02d6  */
            /* JADX WARN: Removed duplicated region for block: B:166:0x02e0  */
            /* JADX WARN: Removed duplicated region for block: B:174:0x030f  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x031d  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x032e  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x0372  */
            /* JADX WARN: Removed duplicated region for block: B:201:0x037c  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:210:0x03c0  */
            /* JADX WARN: Removed duplicated region for block: B:237:0x0444  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x044b  */
            /* JADX WARN: Removed duplicated region for block: B:241:0x0457  */
            /* JADX WARN: Removed duplicated region for block: B:242:0x045a  */
            /* JADX WARN: Removed duplicated region for block: B:243:0x045d  */
            /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x011d  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0133  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0139  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0147  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0163  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x016d  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0176  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0178  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x017c  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x017e  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0180  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0182  */
            @Override // X.InterfaceC2348781Gq9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void sendMsg() {
                /*
                    Method dump skipped, instructions count: 1121
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1734960v8l.sendMsg():void");
            }
        }).sendMsg();
    }

    public static void LJIIJ(Emoji emoji, String str, Map map, Map localExt) {
        String strLJIIJJI;
        String strLJIIJJI2;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        if (!ImLightInteractiveEmojiSettings.LIZ() || str == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        EmojiServiceProxy.get().LJJIL();
        InteractiveEmojiResource interactiveEmojiResourceLIZJ = C1737240vCR.LIZ.LIZJ(emoji.getDisplayName());
        String strLJIJ = null;
        if (interactiveEmojiResourceLIZJ != null) {
            strLJIIJJI = interactiveEmojiResourceLIZJ.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        localExt.put("force_emoji_type", "lite_emoji");
        if (conversationLJII != null) {
            strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
        }
        BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(strLJIIJJI, false, strLJIJ, 2);
        if (baseInteractionMessageConfLIZIZ != null) {
            try {
                C1734980v8n c1734980v8n = new C1734980v8n();
                c1734980v8n.LIZJ(baseInteractionMessageConfLIZIZ.getName());
                c1734980v8n.LIZLLL(1);
                strLJIIJJI2 = GsonUtil.LJIIJJI(c1734980v8n);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.lig9", "fil1ligemmsext1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                strLJIIJJI2 = "";
            }
            map.put("a:light_interaction", strLJIIJJI2);
            map.put("a:light_interaction_mob", strLJIIJJI2);
            map.put("a:msg_not_float", "");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.ILightInteractionService
    public final EntryLightInteractionConf LIZ(String source, String str, String str2, boolean z) {
        EntryLightInteractionListConf entryLightInteractionListConf;
        EntryLightInteractionConf entryLightInteractionConfLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        String str3 = null;
        if (C1754140vdh.LIZJ(str)) {
            IMLog.i("ReverseSenderExpHelper.isLightInteractionReverse");
            return null;
        }
        Map<String, Pair<EntryLightInteractionConf, Long>> map = LJ;
        Pair<EntryLightInteractionConf, Long> pair = (Pair) ((LinkedHashMap) map).get(source);
        if (pair == null || System.currentTimeMillis() - pair.getSecond().longValue() > 60000) {
            C1735120v91 c1735120v91 = C1735120v91.LIZ;
            if (C1754140vdh.LIZJ(str)) {
                IMLog.i("ReverseSenderExpHelper.isLightInteractionReverse");
            } else {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C1730100v0v c1730100v0v = new C1730100v0v(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65535);
                c1730100v0v.LJI = source;
                c1730100v0v.LJIIL = new ALambdaS85S1000000_34(str2, 17);
                IBusinessData iBusinessDataLJJJJLL = iChatRoomServiceLIZIZ.LJJJJLL("light_interaction_entry", c1730100v0v);
                if ((iBusinessDataLJJJJLL instanceof EntryLightInteractionListConf) && (entryLightInteractionListConf = (EntryLightInteractionListConf) iBusinessDataLJJJJLL) != null) {
                    entryLightInteractionConfLIZ = c1735120v91.LIZ(entryLightInteractionListConf, str2);
                    if (entryLightInteractionConfLIZ != null) {
                        if (!ABIMResourceOpt.LIZ() || z) {
                            Task.call(new ACallableS421S0100000_34(entryLightInteractionConfLIZ, 41), ImThreadManager.LJFF());
                        }
                    }
                    pair = new Pair<>(entryLightInteractionConfLIZ, Long.valueOf(System.currentTimeMillis()));
                    map.put(source, pair);
                    IMLog.i("re getEntryConf");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("entry list config is null ");
                    sb.append(source);
                    IMLog.i(StringBuilderCache.release(sb));
                }
            }
            entryLightInteractionConfLIZ = null;
            pair = new Pair<>(entryLightInteractionConfLIZ, Long.valueOf(System.currentTimeMillis()));
            map.put(source, pair);
            IMLog.i("re getEntryConf");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(source);
        sb2.append(" getEntryConf ");
        EntryLightInteractionConf first = pair.getFirst();
        if (first != null) {
            str3 = first.a;
        }
        sb2.append(str3);
        IMLog.i(sb2.toString());
        return pair.getFirst();
    }

    public static boolean LJIJ(Emoji emoji, String cid, String str, String str2, C965080b71 param) {
        String strLJIIJJI;
        String strLJIJ;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!ImLightInteractiveEmojiSettings.LIZ()) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        EmojiServiceProxy.get().LJJIL();
        InteractiveEmojiResource interactiveEmojiResourceLIZJ = C1737240vCR.LIZ.LIZJ(emoji.getDisplayName());
        if (interactiveEmojiResourceLIZJ != null && (strLJIIJJI = interactiveEmojiResourceLIZJ.LJIIJJI()) != null) {
            LightInteractionService lightInteractionService = LIZIZ;
            if (conversationLJII != null) {
                strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
            } else {
                strLJIJ = null;
            }
            if (lightInteractionService.LIZLLL(strLJIIJJI, strLJIJ)) {
                LightInteractionService lightInteractionService2 = LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LIZJ(strLJIIJJI);
                c1735060v8v.LJ(cid);
                Map<String, String> map = param.LJ;
                c1735060v8v.LJI(new C1734970v8m(str2, null, map, map, "chat", false, true, null, null, false, null, null, null, null, null, null, null, 0, str, "lite_emoji", 262050));
                c1735060v8v.LJIIJJI(param.LIZ);
                if (param.LIZIZ != null) {
                    c1735060v8v.LIZLLL();
                }
                c1735060v8v.LJIIIZ(param.LIZJ);
                c1735060v8v.LJIIJ(param.LIZLLL);
                c1735060v8v.LJII(new C1382170lxk(false, 2));
                lightInteractionService2.LIZJ(c1735060v8v.LIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send light:");
                sb.append(strLJIIJJI);
                IMLog.i(StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }
}
