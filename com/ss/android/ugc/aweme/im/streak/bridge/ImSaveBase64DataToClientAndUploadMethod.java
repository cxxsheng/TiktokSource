package com.ss.android.ugc.aweme.im.streak.bridge;

import X.C1744840vOh;
import X.C1744940vOr;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C18I2;
import X.C18I4;
import X.InterfaceC21443818pF;
import X.InterfaceC558310LoI;
import Y.AConsumerS131S0100000_44;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.streak.bridge.ImSaveBase64DataToClientAndUploadMethod;
import com.ss.android.ugc.aweme.im.streak.net.StreakApi;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakWidgetRetrySettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.a0;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S0500000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class ImSaveBase64DataToClientAndUploadMethod extends a0 {
    public static final /* synthetic */ int d = 0;

    public final void LIZJ(String str) {
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LIZLLL(int i, String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "stage");
        if (str != null) {
            c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_MESSAGE, str);
        }
        C1866710yZG.LJFF("im_save_base64_event", c1849320y7D.builder());
    }

    public final void LJFF(List<? extends EncryptUrlModel> list, C18I4 c18i4, CompletionBlock<C18I2> completionBlock) {
        Long lValueOf;
        if (list.size() != 2) {
            return;
        }
        EncryptUrlModel encryptUrlModel = list.get(0);
        EncryptUrlModel encryptUrlModel2 = list.get(1);
        String conversationShortId = c18i4.getConversationShortId();
        Integer numValueOf = null;
        if (conversationShortId != null) {
            lValueOf = Long.valueOf(Long.parseLong(conversationShortId));
        } else {
            lValueOf = null;
        }
        Number petId = c18i4.getPetId();
        if (petId != null) {
            numValueOf = Integer.valueOf(petId.intValue());
        }
        String version = c18i4.getVersion();
        if (lValueOf != null && numValueOf != null && version != null && encryptUrlModel.getOid() != null && encryptUrlModel2.getOid() != null && encryptUrlModel.getSkey() != null && encryptUrlModel2.getSkey() != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("conv_short_id", lValueOf);
            String oid = encryptUrlModel.getOid();
            String str = "";
            if (oid == null) {
                oid = "";
            }
            jsonObject.addProperty("light_pet_elf_uri", oid);
            String oid2 = encryptUrlModel2.getOid();
            if (oid2 == null) {
                oid2 = "";
            }
            jsonObject.addProperty("gray_pet_elf_uri", oid2);
            String skey = encryptUrlModel.getSkey();
            if (skey == null) {
                skey = "";
            }
            jsonObject.addProperty("light_uri_skey", skey);
            String skey2 = encryptUrlModel2.getSkey();
            if (skey2 != null) {
                str = skey2;
            }
            jsonObject.addProperty("gray_uri_skey", str);
            jsonObject.addProperty("pet_elf_id", numValueOf);
            jsonObject.addProperty("version", version);
            StreakApi.LIZ.getClass();
            StreakApi.Companion.LIZIZ.getValue().saveStreakPetScreenshotImage(jsonObject).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS42S0500000_44(lValueOf, (Long) completionBlock, (CompletionBlock<C18I2>) this, (ImSaveBase64DataToClientAndUploadMethod) encryptUrlModel, encryptUrlModel2, (EncryptUrlModel) 1), 55), new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(this, (ImSaveBase64DataToClientAndUploadMethod) completionBlock, (CompletionBlock<C18I2>) 36), 55));
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "params is invalid", null, 4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r19, -3, "base64Data is empty", null, 4, null);
        LIZLLL(1, "base64Data is empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        return;
     */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r18, final com.bytedance.ies.xbridge.model.idl.CompletionBlock r19, com.bytedance.ies.xbridge.XBridgePlatformType r20) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.bridge.ImSaveBase64DataToClientAndUploadMethod.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public final void LJ(final List<String> list, final C18I4 c18i4, final CompletionBlock<C18I2> completionBlock, final int i) {
        BDUploadController bDUploadController = new BDUploadController();
        final HashMap map = new HashMap();
        final Ref.IntRef intRef = new Ref.IntRef();
        bDUploadController.LJI(list, 1, new C1744840vOh(null, 31), new C1744940vOr(0), new InterfaceC21443818pF() { // from class: X.18Mi
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d2) {
            }

            @Override // X.InterfaceC21443818pF
            public final void LJFF() {
                EncryptUrlModel encryptUrlModel = map.get("light_image");
                EncryptUrlModel encryptUrlModel2 = map.get("grey_image");
                if (encryptUrlModel != null && encryptUrlModel2 != null) {
                    ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod = this;
                    Collection<EncryptUrlModel> collectionValues = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    imSaveBase64DataToClientAndUploadMethod.LJFF(CollectionsKt___CollectionsKt.toList(collectionValues), c18i4, completionBlock);
                    List<String> list2 = list;
                    ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod2 = this;
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        imSaveBase64DataToClientAndUploadMethod2.LIZJ((String) it.next());
                    }
                    return;
                }
                if (IMStreakWidgetRetrySettings.LIZ().LIZ() && i < IMStreakWidgetRetrySettings.LIZ().LIZJ()) {
                    if (encryptUrlModel == null) {
                        if (encryptUrlModel2 == null) {
                            this.LJ(list, c18i4, completionBlock, i + 1);
                            ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod3 = this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onAllComplete retryCount is ");
                            sb.append(i);
                            String strRelease = StringBuilderCache.release(sb);
                            imSaveBase64DataToClientAndUploadMethod3.getClass();
                            ImSaveBase64DataToClientAndUploadMethod.LIZLLL(7, strRelease);
                            return;
                        }
                        ImSaveBase64DataToClientAndUploadMethod.LJI(this, list.get(0), true, map, list, c18i4, completionBlock);
                        return;
                    }
                    ImSaveBase64DataToClientAndUploadMethod.LJI(this, list.get(1), false, map, list, c18i4, completionBlock);
                    return;
                }
                this.getClass();
                ImSaveBase64DataToClientAndUploadMethod.LIZLLL(4, "upload error imageList size is not 2");
                CompletionBlock<C18I2> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upload error imageList size is not 2, completeCount is ");
                sb2.append(intRef.element);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
                List<String> list3 = list;
                ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod4 = this;
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    imSaveBase64DataToClientAndUploadMethod4.LIZJ((String) it2.next());
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                String string;
                if (IMStreakWidgetRetrySettings.LIZ().LIZ() && i < IMStreakWidgetRetrySettings.LIZ().LIZJ()) {
                    this.LJ(list, c18i4, completionBlock, i + 1);
                    ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError retryCount is ");
                    sb.append(i);
                    String strRelease = StringBuilderCache.release(sb);
                    imSaveBase64DataToClientAndUploadMethod.getClass();
                    ImSaveBase64DataToClientAndUploadMethod.LIZLLL(7, strRelease);
                    return;
                }
                CompletionBlock<C18I2> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upload error ");
                if (c558620Lon != null) {
                    string = c558620Lon.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
                List<String> list2 = list;
                ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod2 = this;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    imSaveBase64DataToClientAndUploadMethod2.LIZJ((String) it.next());
                }
            }

            @Override // X.InterfaceC21443818pF
            public final void LJIJI(int i2, UrlModel urlModel, String str) {
                EncryptUrlModel encryptUrlModel;
                String oid;
                intRef.element++;
                if ((urlModel instanceof EncryptUrlModel) && (oid = (encryptUrlModel = (EncryptUrlModel) urlModel).getOid()) != null && oid.length() > 0 && str != null) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "streak_pet_light_image", false, 2, (Object) null)) {
                        if (encryptUrlModel.getOid() != null) {
                            map.put("light_image", urlModel);
                        }
                    } else {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "streak_pet_grey_image", false, 2, (Object) null) || encryptUrlModel.getOid() == null) {
                            return;
                        }
                        map.put("grey_image", urlModel);
                    }
                }
            }
        });
    }

    public static void LJI(final ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod, String localPath, final boolean z, final HashMap map, final List list, final C18I4 c18i4, final CompletionBlock completionBlock) {
        final int i = 0;
        imSaveBase64DataToClientAndUploadMethod.getClass();
        BDUploadController bDUploadController = new BDUploadController();
        C1744840vOh c1744840vOh = new C1744840vOh(null, 31);
        C1744940vOr c1744940vOr = new C1744940vOr(0);
        InterfaceC558310LoI interfaceC558310LoI = new InterfaceC558310LoI() { // from class: X.18Mh
            @Override // X.InterfaceC558310LoI
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d2) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                String string;
                CompletionBlock<C18I2> completionBlock2 = completionBlock;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload error ");
                if (c558620Lon != null) {
                    string = c558620Lon.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb), null, 4, null);
                List<String> list2 = list;
                ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod2 = imSaveBase64DataToClientAndUploadMethod;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    imSaveBase64DataToClientAndUploadMethod2.LIZJ((String) it.next());
                }
            }

            @Override // X.InterfaceC558310LoI
            public final void LJ(UrlModel urlModel, String str) {
                EncryptUrlModel encryptUrlModel;
                String oid;
                boolean z2;
                if ((urlModel instanceof EncryptUrlModel) && (oid = (encryptUrlModel = (EncryptUrlModel) urlModel).getOid()) != null && oid.length() > 0) {
                    if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "streak_pet_light_image", false, 2, (Object) null)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && z) {
                        if (encryptUrlModel.getOid() != null) {
                            map.put("light_image", urlModel);
                        }
                    } else if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "streak_pet_grey_image", false, 2, (Object) null) && encryptUrlModel.getOid() != null) {
                        map.put("grey_image", urlModel);
                    }
                    if (map.get("light_image") != null && map.get("grey_image") != null) {
                        ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod2 = imSaveBase64DataToClientAndUploadMethod;
                        Collection<EncryptUrlModel> collectionValues = map.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        imSaveBase64DataToClientAndUploadMethod2.LJFF(CollectionsKt___CollectionsKt.toList(collectionValues), c18i4, completionBlock);
                        List<String> list2 = list;
                        ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod3 = imSaveBase64DataToClientAndUploadMethod;
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            imSaveBase64DataToClientAndUploadMethod3.LIZJ((String) it.next());
                        }
                        return;
                    }
                    imSaveBase64DataToClientAndUploadMethod.getClass();
                    ImSaveBase64DataToClientAndUploadMethod.LIZLLL(4, "upload error imageList size is not 2");
                    CompletionBlock<C18I2> completionBlock2 = completionBlock;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload error imageList size is not 2, completeCount is ");
                    sb.append(i);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb), null, 4, null);
                }
            }
        };
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        bDUploadController.LJIIJ(localPath, c1744840vOh, 1, false, interfaceC558310LoI, 0, c1744940vOr);
    }
}
