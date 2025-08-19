package com.ss.android.ugc.aweme.im.utils;

import X.C000G;
import X.C1738910vF8;
import X.C1740710vI2;
import X.C1741480vJH;
import X.C1741790vJm;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C20456814uR;
import X.InterfaceC1741830vJq;
import X.InterfaceC558330LoK;
import X.InterfaceC559030LpS;
import Y.ACallableS8S2000000_34;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ABAddEmojiUploadOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.CollectPictureHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CollectPictureHelper {
    public static final String LIZ;
    public static final InterfaceC559030LpS LIZIZ;
    public static final List<String> LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static boolean LJ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
        sb.append("/collect/");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = C1866710yZG.LIZLLL();
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"medium", "", "thumb", "large", "still"});
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(732));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(731));
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && C1900090zR6.LJIILL(str)) {
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static void LIZ(String str, boolean z) {
        EmojiBusinessMobHelper.LJJIIJ();
        if (!TextUtils.isEmpty(str) && z) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), str, 0, 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HashMap LIZJ(Message message, HashMap map) {
        String str;
        String conversationId;
        String conversationId2;
        HashMap map2 = new HashMap();
        map2.put("emoji_source", "personal_upload");
        if (message != null && C20456814uR.LIZIZ(message)) {
            str = "group";
        } else {
            str = "private";
        }
        map2.put("chat_type", str);
        String str2 = "";
        if (message == null || (conversationId = message.getConversationId()) == null) {
            conversationId = "";
        }
        map2.put("conversation_id", conversationId);
        if (message == null || (conversationId2 = message.getConversationId()) == null) {
            conversationId2 = "";
        }
        map2.put("to_user_id", String.valueOf(C1754620veT.LJ(conversationId2)));
        map2.put("enter_from", "chat");
        if (map != null && map.get("enter_from") != null) {
            Object obj = map.get("enter_from");
            if (obj != 0) {
                str2 = obj;
            }
            map2.put("enter_from", str2);
        }
        return map2;
    }

    public static void LJI(String str, InterfaceC558330LoK interfaceC558330LoK, StoryPictureContent storyPictureContent) {
        boolean z;
        String str2;
        PhotoParam photoParam = new PhotoParam();
        photoParam.setPath(str);
        photoParam.setWidth(storyPictureContent.getWidth());
        photoParam.setHeight(storyPictureContent.getHeight());
        if (storyPictureContent.getType() == 2703) {
            z = true;
        } else {
            z = false;
        }
        photoParam.setGif(z);
        if (photoParam.isGif()) {
            str2 = "image/gif";
        } else {
            str2 = "image";
        }
        photoParam.setMime(str2);
        IMInternalProxy.get().getEmojiService().LJII(photoParam, interfaceC558330LoK);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0vF8] */
    public static C1738910vF8 LIZLLL(final String str, final boolean z, final String str2, final StoryPictureContent storyPictureContent, final Message message, final HashMap map) {
        final HashMap mapLIZJ = LIZJ(message, map);
        Object obj = map.get("enter_method");
        if (obj == null) {
            obj = "";
        }
        mapLIZJ.put("enter_method", obj);
        mapLIZJ.putAll(LIZJ(message, map));
        return new InterfaceC558330LoK() { // from class: X.0vF8
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
            @Override // X.InterfaceC558370LoO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C558620Lon r10) {
                /*
                    r9 = this;
                    r6 = 1
                    r5 = 0
                    if (r10 == 0) goto L73
                    java.lang.Long r0 = r10.LIZIZ
                    if (r0 == 0) goto L73
                    long r3 = r0.longValue()
                    r1 = -2
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L73
                    java.lang.String r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZ
                    android.content.Context r1 = X.C1740710vI2.LIZJ()
                    r0 = 2131836588(0x7f113eac, float:1.9306347E38)
                    java.lang.String r1 = r1.getString(r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZ(r1, r6)
                L27:
                    if (r10 == 0) goto L71
                    java.lang.Long r8 = r10.LIZIZ
                L2b:
                    java.lang.String r7 = "status"
                    if (r8 == 0) goto L69
                    long r3 = r8.longValue()
                    r1 = -3
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L57
                    X.0LpS r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZIZ
                    java.lang.String r2 = "too_small_fail"
                    r0.LJJIFFI(r7, r2)
                L40:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper.LIZ
                    com.bytedance.im.core.model.Message r0 = r1
                    java.lang.String r1 = r0.getConversationId()
                    java.util.HashMap<java.lang.String, java.lang.String> r0 = r2
                    com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper.LJIJ(r1, r2, r0, r6, r5)
                    boolean r0 = r3
                    if (r0 == 0) goto L56
                    java.lang.String r0 = r4
                    com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZIZ(r0)
                L56:
                    return
                L57:
                    long r3 = r8.longValue()
                    r1 = -4
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L69
                    X.0LpS r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZIZ
                    java.lang.String r2 = "too_large_fail"
                    r0.LJJIFFI(r7, r2)
                    goto L40
                L69:
                    X.0LpS r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZIZ
                    java.lang.String r2 = "other_fail"
                    r0.LJJIFFI(r7, r2)
                    goto L40
                L71:
                    r8 = 0
                    goto L2b
                L73:
                    java.lang.String r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZ
                    if (r10 == 0) goto L7b
                    java.lang.String r0 = r10.LIZJ
                    if (r0 != 0) goto L7d
                L7b:
                    java.lang.String r0 = ""
                L7d:
                    com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZ(r0, r5)
                    goto L27
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1738910vF8.LIZJ(X.0Lon):void");
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str3, boolean z2) {
                String md5;
                String uri = null;
                if (ABAddEmojiUploadOpt.LIZ()) {
                    EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
                    if (originUrl == null || (md5 = originUrl.getMd5()) == null) {
                        md5 = storyPictureContent.getMd5();
                    }
                } else {
                    md5 = null;
                }
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH c1741480vJH = C1741480vJH.LIZ;
                String str4 = str;
                if (urlModel != null) {
                    uri = urlModel.getUri();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str5 = str2;
                Message message2 = message;
                HashMap<String, String> map2 = map;
                if (str5 == null) {
                    str5 = "";
                }
                linkedHashMap.put("enter_method", str5);
                linkedHashMap.putAll(CollectPictureHelper.LIZJ(message2, map2));
                if (!c1741480vJH.LIZJ(str4, str3, linkedHashMap, uri, md5)) {
                    CollectPictureHelper.LIZ("", false);
                }
                if (z) {
                    CollectPictureHelper.LIZIZ(str);
                }
            }
        };
    }

    public static void LJFF(final String str, final C1738910vF8 c1738910vF8, final StoryPictureContent storyPictureContent, final boolean z, final Message message, final HashMap map) {
        final String md5;
        if (ABAddEmojiUploadOpt.LIZ()) {
            EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
            if (originUrl == null || (md5 = originUrl.getMd5()) == null) {
                md5 = storyPictureContent.getMd5();
            }
        } else {
            md5 = null;
        }
        ImTask.callInBackground("CollectPictureHelper_tryAddOrToTopEmojiAsync", new ACallableS8S2000000_34(str, md5, 1)).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.im.utils.CollectPictureHelper$tryAddOrToTopEmojiAsync$2
            @Override // bolts.Continuation
            public final Object then(Task<Emoji> task) {
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(task, "task");
                Emoji result = task.getResult();
                InterfaceC559030LpS interfaceC559030LpS = CollectPictureHelper.LIZIZ;
                interfaceC559030LpS.builder().clear();
                interfaceC559030LpS.LJJIFFI(Scene.SCENE_SERVICE, "chat");
                String str4 = "";
                boolean z2 = false;
                if (result != null) {
                    interfaceC559030LpS.LJJIFFI("is_new", "0");
                    HashMap mapLIZJ = CollectPictureHelper.LIZJ(message, map);
                    HashMap<String, String> map2 = map;
                    Message message2 = message;
                    if (map2 != null && (str3 = map2.get("enter_method")) != null) {
                        str4 = str3;
                    }
                    mapLIZJ.put("enter_method", str4);
                    mapLIZJ.putAll(CollectPictureHelper.LIZJ(message2, map2));
                    EmojiServiceProxy.get().LJIILLIIL();
                    if (!C1741480vJH.LIZ.LJIIZILJ(true, true, "", mapLIZJ, result)) {
                        if (C000G.LIZ != 1) {
                            interfaceC559030LpS.LJJIFFI("status", "other_fail");
                            Lazy lazy = EmojiBusinessMobHelper.LIZ;
                            EmojiBusinessMobHelper.LJIJ(message.getConversationId(), "other_fail", mapLIZJ, true, false);
                        }
                    } else if (C000G.LIZ != 1) {
                        interfaceC559030LpS.LJJIFFI("status", "success");
                        Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                        EmojiBusinessMobHelper.LJIJ(message.getConversationId(), "success", mapLIZJ, true, false);
                        return null;
                    }
                    return null;
                }
                interfaceC559030LpS.LJJIFFI("is_new", ProfileManager.VERSION);
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH c1741480vJH = C1741480vJH.LIZ;
                if (c1741480vJH.LJIIIIZZ()) {
                    C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f1143b7, 0, 12);
                    return null;
                }
                if (ABAddEmojiUploadOpt.LIZ()) {
                    final String str5 = md5;
                    if (str5 != null && str5.length() != 0) {
                        EmojiServiceProxy.get().LJIILLIIL();
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str5);
                        final String str6 = str;
                        final InterfaceC558330LoK interfaceC558330LoK = c1738910vF8;
                        final StoryPictureContent storyPictureContent2 = storyPictureContent;
                        final boolean z3 = z;
                        final Message message3 = message;
                        final HashMap<String, String> map3 = map;
                        c1741480vJH.LJIIJJI("", listListOf, new Function1<Map<String, ? extends Emoji>, Unit>() { // from class: com.ss.android.ugc.aweme.im.utils.CollectPictureHelper$tryAddOrToTopEmojiAsync$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Emoji> map4) {
                                Emoji emoji;
                                String uri;
                                String uri2;
                                Map<String, ? extends Emoji> map5 = map4;
                                if (map5 != null && (emoji = map5.get(str5)) != null) {
                                    String str7 = CollectPictureHelper.LIZ;
                                    final String str8 = str6;
                                    String str9 = str5;
                                    final boolean z4 = z3;
                                    final Message message4 = message3;
                                    final HashMap<String, String> map6 = map3;
                                    ArrayList arrayList = new ArrayList();
                                    UrlModel animateUrl = emoji.getAnimateUrl();
                                    String str10 = "";
                                    if (animateUrl == null || (uri = animateUrl.getUri()) == null) {
                                        uri = "";
                                    }
                                    UrlModel animateUrl2 = emoji.getAnimateUrl();
                                    if (animateUrl2 != null && (uri2 = animateUrl2.getUri()) != null) {
                                        str10 = uri2;
                                    }
                                    int height = emoji.getHeight();
                                    int width = emoji.getWidth();
                                    String animateType = emoji.getAnimateType();
                                    if (animateType == null) {
                                        animateType = "jpeg";
                                    }
                                    arrayList.add(new C1741790vJm(str8, uri, str10, str9, height, width, animateType, 128));
                                    EmojiServiceProxy.get().LJIILLIIL();
                                    C1741480vJH.LIZ.LIZLLL(arrayList, null, new InterfaceC1741830vJq() { // from class: X.0vF9
                                        @Override // X.InterfaceC1741830vJq
                                        public final void LJIILJJIL(int i, int i2) {
                                        }

                                        @Override // X.InterfaceC1741830vJq
                                        public final void onError(String toastMsg) {
                                            Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
                                            if (!TextUtils.isEmpty(toastMsg)) {
                                                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), toastMsg, 0, 12);
                                            }
                                            if (z4) {
                                                String str11 = CollectPictureHelper.LIZ;
                                                CollectPictureHelper.LIZIZ(str8);
                                            }
                                        }

                                        @Override // X.InterfaceC1741830vJq
                                        public final void LIZ(int i, List emojiList) {
                                            Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            Message message5 = message4;
                                            HashMap<String, String> map7 = map6;
                                            linkedHashMap.put("enter_method", "long_press");
                                            linkedHashMap.putAll(CollectPictureHelper.LIZJ(message5, map7));
                                            Lazy lazy3 = EmojiBusinessMobHelper.LIZ;
                                            EmojiBusinessMobHelper.LJIJ(message4.getConversationId(), "success", linkedHashMap, true, false);
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
                                        @Override // X.InterfaceC1741830vJq
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void LIZIZ(int r5, java.lang.String r6, X.C1741810vJo r7) {
                                            /*
                                                r4 = this;
                                                java.lang.String r0 = "result"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                                if (r5 == 0) goto L44
                                                r0 = 1
                                                if (r5 == r0) goto L40
                                                r0 = 3
                                                if (r5 == r0) goto L44
                                                r0 = 4
                                                if (r5 == r0) goto L3c
                                                r1 = 2131836579(0x7f113ea3, float:1.9306329E38)
                                            L13:
                                                android.content.Context r0 = X.C1740710vI2.LIZJ()
                                                java.lang.String r3 = r0.getString(r1)
                                                java.lang.String r0 = "getString(...)"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                                                boolean r0 = android.text.TextUtils.isEmpty(r3)
                                                if (r0 != 0) goto L30
                                                android.content.Context r2 = X.C1740710vI2.LIZJ()
                                                r1 = 0
                                                r0 = 12
                                                X.C1745020vOz.LJIIIIZZ(r2, r3, r1, r0)
                                            L30:
                                                boolean r0 = r3
                                                if (r0 == 0) goto L3b
                                                java.lang.String r0 = com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZ
                                                java.lang.String r0 = r4
                                                com.ss.android.ugc.aweme.im.utils.CollectPictureHelper.LIZIZ(r0)
                                            L3b:
                                                return
                                            L3c:
                                                r1 = 2131836578(0x7f113ea2, float:1.9306327E38)
                                                goto L13
                                            L40:
                                                r1 = 2131836573(0x7f113e9d, float:1.9306317E38)
                                                goto L13
                                            L44:
                                                r1 = 2131836580(0x7f113ea4, float:1.930633E38)
                                                goto L13
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C1738920vF9.LIZIZ(int, java.lang.String, X.0vJo):void");
                                        }
                                    });
                                } else {
                                    String str11 = CollectPictureHelper.LIZ;
                                    CollectPictureHelper.LJI(str6, interfaceC558330LoK, storyPictureContent2);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return null;
                    }
                    CollectPictureHelper.LJI(str, c1738910vF8, storyPictureContent);
                    return null;
                }
                PhotoParam photoParam = new PhotoParam();
                String str7 = str;
                StoryPictureContent storyPictureContent3 = storyPictureContent;
                photoParam.setPath(str7);
                photoParam.setWidth(storyPictureContent3.getWidth());
                photoParam.setHeight(storyPictureContent3.getHeight());
                if (storyPictureContent3.getType() == 2703) {
                    z2 = true;
                }
                photoParam.setGif(z2);
                if (photoParam.isGif()) {
                    str2 = "image/gif";
                } else {
                    str2 = "image";
                }
                photoParam.setMime(str2);
                IMInternalProxy.get().getEmojiService().LJII(photoParam, c1738910vF8);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
