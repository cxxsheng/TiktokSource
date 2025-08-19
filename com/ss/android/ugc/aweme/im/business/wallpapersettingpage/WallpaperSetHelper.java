package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.AbstractC558430LoU;
import X.C0FEA;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C553000Lfj;
import X.C553440LgR;
import X.C558160Lo3;
import X.C558170Lo4;
import X.C558280LoF;
import X.C580930Mjg;
import X.InterfaceC558330LoK;
import Y.ACallableS110S0200000_13;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS764S0100000_13;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMChatWallpaperCardCompatibleSetting;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperApi;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSetHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperSetHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        IMUser iMUserLJIJJLI;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null || !conversationLJII.isSingleChat() || ((iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "ChatWallpaperHelper-isSyncable")) != null && iMUserLJIJJLI.getFollowStatus() == 2 && !iMUserLJIJJLI.isBlock())) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (conversationLJII.isSingleChat()) {
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "ChatWallpaperHelper-isSyncable");
            if (iMUserLJIJJLI == null || iMUserLJIJJLI.getFollowStatus() != 2 || iMUserLJIJJLI.isBlock()) {
                return false;
            }
        } else {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (!GroupConfigsManager.LLIIL(conversationLJII) || IMWallpaperConfigSetting.LIZ().LIZLLL() != 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Lo1] */
    public static BehaviorSubject LJI(final String conversationId, final long j, final PhotoParam photoParam, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        final C558170Lo4 c558170Lo4 = new C558170Lo4(i);
        c558170Lo4.LIZIZ = Long.valueOf(System.currentTimeMillis());
        final ?? r3 = new InterfaceC558330LoK() { // from class: X.0Lo1
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                Long l;
                BehaviorSubject<C553000Lfj> behaviorSubject = behaviorSubjectCreate;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadAndUpdateWallpaper errorInfo=");
                sb.append(c558620Lon);
                behaviorSubject.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                C558170Lo4 c558170Lo42 = c558170Lo4;
                if (c558620Lon != null) {
                    l = c558620Lon.LIZIZ;
                } else {
                    l = null;
                }
                c558170Lo42.LJFF = l;
                c558170Lo42.LIZ(1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorInfo=");
                sb2.append(c558620Lon);
                IMLog.LIZLLL("WallpaperSetHelper", "uploadAndUpdateWallpaper,upload onThrowable", new IllegalStateException(StringBuilderCache.release(sb2)));
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(final UrlModel urlModel, String str, boolean z2) {
                String uri;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c558170Lo4.LIZJ = Long.valueOf(jCurrentTimeMillis);
                if (urlModel != null && (uri = urlModel.getUri()) != null && uri.length() != 0) {
                    c558170Lo4.LIZLLL = Long.valueOf(jCurrentTimeMillis);
                    ChatWallpaperApi.LIZ.getClass();
                    ChatWallpaperApi chatWallpaperApiLIZ = C553440LgR.LIZ();
                    long j2 = j;
                    int i2 = i;
                    String uri2 = urlModel.getUri();
                    Intrinsics.checkNotNull(uri2);
                    Observable<BaseResponse> observableSubscribeOn = chatWallpaperApiLIZ.updateSetting(j2, i2, uri2, z, 0L, 0).subscribeOn(ImThreadManager.LIZLLL());
                    final C558170Lo4 c558170Lo42 = c558170Lo4;
                    final BehaviorSubject<C553000Lfj> behaviorSubject = behaviorSubjectCreate;
                    final String str2 = conversationId;
                    final int i3 = i;
                    final PhotoParam photoParam2 = photoParam;
                    observableSubscribeOn.subscribe(new AConsumerS100S0100000_13((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSetHelper$uploadAndUpdateWallpaper$1$onComplete$disposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                            c558170Lo42.LJ = Long.valueOf(System.currentTimeMillis());
                            behaviorSubject.onNext(new C553000Lfj());
                            final String str3 = str2;
                            final int i4 = i3;
                            final UrlModel urlModel2 = urlModel;
                            final PhotoParam photoParam3 = photoParam2;
                            C580930Mjg.LIZIZ(new Runnable() { // from class: X.0Lo0
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str4;
                                    ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(str3);
                                    if (chatWallpaperHelperLIZ != null) {
                                        int i5 = i4;
                                        String uri3 = urlModel2.getUri();
                                        if (uri3 == null) {
                                            uri3 = "";
                                        }
                                        List<String> urlList = urlModel2.getUrlList();
                                        if (urlList != null) {
                                            str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                                        } else {
                                            str4 = null;
                                        }
                                        chatWallpaperHelperLIZ.LJII(i5, uri3, str4, urlModel2, photoParam3);
                                    }
                                }
                            });
                            c558170Lo42.LIZ(0);
                            return Unit.INSTANCE;
                        }
                    }, 68), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(c558170Lo4, (C558170Lo4) behaviorSubjectCreate, (BehaviorSubject<C553000Lfj>) 87), 68));
                    return;
                }
                behaviorSubjectCreate.onError(new IllegalStateException("uploadAndUpdateWallpaper, upload result is null"));
                c558170Lo4.LIZ(1);
                IMLog.e("WallpaperSetHelper", "uploadAndUpdateWallpaper, upload result is null");
            }
        };
        ImTask.callInBackground("WallpaperImageHelper_onComplete", new ACallableS110S0200000_13(new InterfaceC558330LoK() { // from class: X.0LoM
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                r3.LIZIZ(d);
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                r3.LIZJ(c558620Lon);
                HashMap map = new HashMap();
                map.put("tag", "ChatWallpaperHelper");
                if (c558620Lon != null) {
                    Long l = c558620Lon.LIZIZ;
                    if (l != null) {
                        map.put("error_code", Long.valueOf(l.longValue()));
                    }
                    String str = c558620Lon.LIZJ;
                    if (str != null) {
                        map.put("error_msg", str);
                    }
                }
                C568800MCl.LJIIJ("message_upload_image_error", map);
                String string = map.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                IMLog.e("ChatWallpaperHelper", string);
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z2) {
                r3.LJIILL(urlModel, str, z2);
            }
        }, photoParam, 9));
        return behaviorSubjectCreate;
    }

    public static void LIZJ(String conversationId, String str, EncryptUrlModel encryptUrlModel, String photoSource, PhotoParam photoParam) {
        int i;
        EncryptUrlModel encryptUrlModel2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(photoSource, "photoSource");
        if (encryptUrlModel == null) {
            return;
        }
        ChatWallpaperCardContent chatWallpaperCardContent = new ChatWallpaperCardContent();
        chatWallpaperCardContent.setEncryptUrlModel(encryptUrlModel);
        if (IMChatWallpaperCardCompatibleSetting.LIZ() && (encryptUrlModel2 = chatWallpaperCardContent.getEncryptUrlModel()) != null) {
            encryptUrlModel2.setUri(str);
        }
        String oid = encryptUrlModel.getOid();
        if (oid != null && oid.length() != 0) {
            i = 11500;
        } else {
            i = 11501;
        }
        chatWallpaperCardContent.setType(i);
        chatWallpaperCardContent.setObjectDesc(C0FEA.LIZ(R.string.__res_0x7f113cf6));
        chatWallpaperCardContent.setSubjectDesc(C0FEA.LIZ(R.string.__res_0x7f113cf9));
        chatWallpaperCardContent.setTitle(C0FEA.LIZ(R.string.__res_0x7f113cfa));
        if (photoParam != null) {
            chatWallpaperCardContent.setPicturePath(MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 16));
        }
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
        c1743650vMmLIZIZ.LJIIJ(chatWallpaperCardContent);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String picturePath = chatWallpaperCardContent.getPicturePath(null);
        if (picturePath != null) {
            linkedHashMap.put("ext_picture_local_path", picturePath);
        }
        linkedHashMap.put("photo_source", photoSource);
        c1743650vMmLIZIZ.LIZ.LJII = linkedHashMap;
        C1724660us9 c1724660us9 = new C1724660us9();
        c1724660us9.LIZ = "chat_setting";
        c1724660us9.LIZIZ = "set_background";
        c1743650vMmLIZIZ.LJI(c1724660us9);
        c1743650vMmLIZIZ.LJII();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Lo2, X.0LoK] */
    public static BehaviorSubject LJII(final String conversationId, final long j, final PhotoParam photoParam, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        final C558170Lo4 c558170Lo4 = new C558170Lo4(i);
        c558170Lo4.LIZIZ = Long.valueOf(System.currentTimeMillis());
        final ?? r5 = new InterfaceC558330LoK() { // from class: X.0Lo2
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                Long l;
                BehaviorSubject<C553000Lfj> behaviorSubject = behaviorSubjectCreate;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" uploadAndUpdateWallpaperV1 errorInfo=");
                sb.append(c558620Lon);
                behaviorSubject.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                C558170Lo4 c558170Lo42 = c558170Lo4;
                if (c558620Lon != null) {
                    l = c558620Lon.LIZIZ;
                } else {
                    l = null;
                }
                c558170Lo42.LJFF = l;
                c558170Lo42.LIZ(1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorInfo=");
                sb2.append(c558620Lon);
                IMLog.LIZLLL("WallpaperSetHelper", "uploadAndUpdateWallpaperV1,upload onThrowable", new IllegalStateException(StringBuilderCache.release(sb2)));
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(final UrlModel urlModel, String str, boolean z2) {
                EncryptUrlModel encryptUrlModel;
                String oid;
                String skey;
                C558160Lo3 c558160Lo3;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c558170Lo4.LIZJ = Long.valueOf(jCurrentTimeMillis);
                if ((urlModel instanceof EncryptUrlModel) && (oid = (encryptUrlModel = (EncryptUrlModel) urlModel).getOid()) != null && oid.length() != 0 && (skey = encryptUrlModel.getSkey()) != null && skey.length() != 0) {
                    c558170Lo4.LIZLLL = Long.valueOf(jCurrentTimeMillis);
                    if (IMChatWallpaperCardCompatibleSetting.LIZ()) {
                        c558160Lo3 = new C558160Lo3();
                        c558160Lo3.LJ(encryptUrlModel.getOid());
                        c558160Lo3.LIZLLL(encryptUrlModel.getMd5());
                        c558160Lo3.LJFF(encryptUrlModel.getSkey());
                        c558160Lo3.LJI(encryptUrlModel.getUri());
                    } else {
                        c558160Lo3 = new C558160Lo3();
                        c558160Lo3.LJ(encryptUrlModel.getOid());
                        c558160Lo3.LIZLLL(encryptUrlModel.getMd5());
                        c558160Lo3.LJFF(encryptUrlModel.getSkey());
                    }
                    final String strLJIIJJI = GsonUtil.LJIIJJI(c558160Lo3);
                    ChatWallpaperApi.LIZ.getClass();
                    Observable<BaseResponse> observableSubscribeOn = C553440LgR.LIZ().updateSetting(j, i, strLJIIJJI, z, 0L, 1).subscribeOn(ImThreadManager.LIZLLL());
                    final C558170Lo4 c558170Lo42 = c558170Lo4;
                    final BehaviorSubject<C553000Lfj> behaviorSubject = behaviorSubjectCreate;
                    final int i2 = i;
                    final boolean z3 = z;
                    final String str2 = conversationId;
                    final PhotoParam photoParam2 = photoParam;
                    observableSubscribeOn.subscribe(new AConsumerS100S0100000_13((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSetHelper$uploadAndUpdateWallpaperV1$1$onComplete$disposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                            c558170Lo42.LJ = Long.valueOf(System.currentTimeMillis());
                            behaviorSubject.onNext(new C553000Lfj());
                            C580930Mjg.LIZIZ(new Runnable(i2, z3, str2, strLJIIJJI, urlModel, photoParam2) { // from class: X.0Lnz
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ int a;
                                public final /* synthetic */ boolean b;
                                public final /* synthetic */ String c;
                                public final /* synthetic */ UrlModel d;
                                public final /* synthetic */ PhotoParam e;

                                {
                                    this.d = urlModel;
                                    this.e = photoParam;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (ImChatBgFullScreenAdvanceExperiment.LIZIZ() && this.a != 3 && this.b) {
                                        WallpaperSetHelper.LIZJ(this.c, this.d.getUri(), (EncryptUrlModel) this.d, "album", this.e);
                                    }
                                    ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(this.c);
                                    if (chatWallpaperHelperLIZ != null) {
                                        int i3 = this.a;
                                        String oid2 = ((EncryptUrlModel) this.d).getOid();
                                        if (oid2 == null) {
                                            oid2 = "";
                                        }
                                        chatWallpaperHelperLIZ.LJII(i3, oid2, "", this.d, this.e);
                                    }
                                }
                            });
                            c558170Lo42.LIZ(0);
                            return Unit.INSTANCE;
                        }
                    }, 68), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(c558170Lo4, (C558170Lo4) behaviorSubjectCreate, (BehaviorSubject<C553000Lfj>) 88), 68));
                    return;
                }
                behaviorSubjectCreate.onError(new IllegalStateException(" uploadAndUpdateWallpaperV1, upload result is null"));
                c558170Lo4.LIZ(1);
                IMLog.e("WallpaperSetHelper", "uploadAndUpdateWallpaperV1, upload result is null");
            }
        };
        if (IMChatWallpaperCardCompatibleSetting.LIZ()) {
            Observable observableCreate = Observable.create(new AOSubscribeS764S0100000_13(photoParam, 2));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableCreate2 = Observable.create(new AOSubscribeS764S0100000_13(photoParam, 3));
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            Observable.zip(observableCreate, observableCreate2, new BiFunction<AbstractC558430LoU, AbstractC558430LoU, AbstractC558430LoU>() { // from class: X.0LoR
                @Override // io.reactivex.functions.BiFunction
                public final AbstractC558430LoU apply(AbstractC558430LoU abstractC558430LoU, AbstractC558430LoU abstractC558430LoU2) {
                    String uri;
                    AbstractC558430LoU t1 = abstractC558430LoU;
                    AbstractC558430LoU t2 = abstractC558430LoU2;
                    Intrinsics.checkNotNullParameter(t1, "t1");
                    Intrinsics.checkNotNullParameter(t2, "t2");
                    if ((t1 instanceof C558410LoS) && (t2 instanceof C558410LoS)) {
                        UrlModel urlModel = ((C558410LoS) t2).LIZIZ;
                        if (urlModel != null) {
                            UrlModel urlModel2 = ((C558410LoS) t1).LIZIZ;
                            if (urlModel2 != null) {
                                uri = urlModel2.getUri();
                            } else {
                                uri = null;
                            }
                            urlModel.setUri(uri);
                        }
                    } else if (t1 instanceof C558420LoT) {
                        return t1;
                    }
                    return t2;
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13((InterfaceC558330LoK) r5, 450), 65), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(355), 65));
            return behaviorSubjectCreate;
        }
        ImTask.callInBackground("WallpaperImageHelper_onComplete", new ACallableS110S0200000_13(new InterfaceC558330LoK() { // from class: X.0LoN
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                r5.LIZIZ(d);
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                r5.LIZJ(c558620Lon);
                HashMap map = new HashMap();
                map.put("tag", "ChatWallpaperHelper");
                if (c558620Lon != null) {
                    Long l = c558620Lon.LIZIZ;
                    if (l != null) {
                        map.put("error_code", Long.valueOf(l.longValue()));
                    }
                    String str = c558620Lon.LIZJ;
                    if (str != null) {
                        map.put("error_msg", str);
                    }
                }
                C568800MCl.LJIIJ("message_upload_image_error", map);
                String string = map.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                IMLog.e("ChatWallpaperHelper", string);
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z2) {
                r5.LJIILL(urlModel, str, z2);
            }
        }, photoParam, 10));
        return behaviorSubjectCreate;
    }

    public static Observable LIZLLL(final String conversationId, long j, final String uri, final String str, final int i, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final C558170Lo4 c558170Lo4 = new C558170Lo4(i);
        c558170Lo4.LIZLLL = Long.valueOf(System.currentTimeMillis());
        ChatWallpaperApi.LIZ.getClass();
        Observable<R> map = C553440LgR.LIZ().updateSetting(j, i, uri, z, 0L, 0).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c558170Lo4, 453), 68)).map(new AFunctionS446S0100000_13(new Function1<BaseResponse, C553000Lfj>() { // from class: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSetHelper$updateWallpaper$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C553000Lfj invoke(BaseResponse baseResponse) {
                BaseResponse it = baseResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                c558170Lo4.LJ = Long.valueOf(System.currentTimeMillis());
                c558170Lo4.LIZ(0);
                ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(conversationId);
                if (chatWallpaperHelperLIZ != null) {
                    chatWallpaperHelperLIZ.LJII(i, uri, str, null, null);
                }
                return new C553000Lfj();
            }
        }, 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJ(final String conversationId, long j, final EncryptUrlModel urlModel, final int i, final boolean z, long j2, final String str) {
        C558160Lo3 c558160Lo3;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        final C558170Lo4 c558170Lo4 = new C558170Lo4(i);
        c558170Lo4.LIZLLL = Long.valueOf(System.currentTimeMillis());
        if (IMChatWallpaperCardCompatibleSetting.LIZ()) {
            c558160Lo3 = new C558160Lo3();
            c558160Lo3.LJ(urlModel.getOid());
            c558160Lo3.LIZLLL(urlModel.getMd5());
            c558160Lo3.LJFF(urlModel.getSkey());
            c558160Lo3.LJI(str);
        } else {
            c558160Lo3 = new C558160Lo3();
            c558160Lo3.LJ(urlModel.getOid());
            c558160Lo3.LIZLLL(urlModel.getMd5());
            c558160Lo3.LJFF(urlModel.getSkey());
        }
        final String strLJIIJJI = GsonUtil.LJIIJJI(c558160Lo3);
        ChatWallpaperApi.LIZ.getClass();
        Observable<R> map = C553440LgR.LIZ().updateSetting(j, i, strLJIIJJI, z, j2, 1).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c558170Lo4, 454), 68)).map(new AFunctionS446S0100000_13(new Function1<BaseResponse, C553000Lfj>() { // from class: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSetHelper$updateWallpaperV1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C553000Lfj invoke(BaseResponse baseResponse) {
                BaseResponse it = baseResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                c558170Lo4.LJ = Long.valueOf(System.currentTimeMillis());
                c558170Lo4.LIZ(0);
                if (ImChatBgFullScreenAdvanceExperiment.LIZIZ() && z && i != 3) {
                    WallpaperSetHelper.LIZJ(conversationId, str, urlModel, "system", null);
                }
                ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(conversationId);
                if (chatWallpaperHelperLIZ != null) {
                    int i2 = i;
                    String oid = urlModel.getOid();
                    if (oid == null) {
                        oid = "";
                    }
                    chatWallpaperHelperLIZ.LJII(i2, oid, "", urlModel, null);
                }
                return new C553000Lfj();
            }
        }, 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
