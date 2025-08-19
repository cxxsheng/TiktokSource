package com.bytedance.ies.argus.strategy.provider.client;

import X.AbstractC1522550pcA;
import X.AbstractC1522570pcC;
import X.AbstractC1523690pe0;
import X.C1522380pbt;
import X.C1523700pe1;
import X.C1523860peH;
import X.C1524030peY;
import X.C1524080ped;
import X.C1524130pei;
import X.C1524210peq;
import X.C1524970pg4;
import X.C1524980pg5;
import X.C1524990pg6;
import X.C1525000pg7;
import android.util.Base64;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusShouldInterceptResponseVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.SequenceInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.ALambdaS11S1500000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class WebMainFrameScriptInjectStrategyProvider extends AbstractC1522550pcA {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.AbstractC1522550pcA
    public final ArgusStrategyProviderType LIZIZ() {
        return ArgusStrategyProviderType.WebMainFrameScriptInject;
    }

    public final WebResourceResponse LIZJ(WebResourceResponse webResourceResponse, List<C1525000pg7> list, Pair<String, String> pair) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<!DOCTYPE html>");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, new ALambdaS915S0100000_31(this, 70), 30, null));
        String strRelease = StringBuilderCache.release(sb);
        String mimeType = webResourceResponse.getMimeType();
        String encoding = webResourceResponse.getEncoding();
        byte[] bytes = strRelease.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        WebResourceResponse webResourceResponse2 = new WebResourceResponse(mimeType, encoding, new SequenceInputStream(new ByteArrayInputStream(bytes), webResourceResponse.getData()));
        Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
        if (pair != null) {
            responseHeaders.put(pair.getFirst(), pair.getSecond());
        }
        webResourceResponse2.setResponseHeaders(responseHeaders);
        try {
            webResourceResponse2.setStatusCodeAndReasonPhrase(webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
            Result.m1866constructorimpl(Unit.INSTANCE);
            return webResourceResponse2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.str.pro4.cli.WebMainFrameScriptInjectStrategyProvider", "getFinalResponse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return webResourceResponse2;
        }
    }

    @Override // X.AbstractC1522550pcA
    public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) throws NoSuchAlgorithmException {
        C1524980pg5 c1524980pg5LJIIIIZZ;
        Map.Entry entry;
        boolean z;
        boolean z2;
        String strRelease;
        C1524990pg6 c1524990pg6;
        Set<Map.Entry<String, String>> setEntrySet;
        Object next;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = context.LIZJ;
        PARAMS params = aspectContext.LIZIZ;
        C1524030peY<REWRITE_PAYLOAD> c1524030peY = context.LIZIZ;
        C1524210peq c1524210peq = c1524030peY.LIZIZ;
        AbstractC1522570pcC<?> abstractC1522570pcC = aspectContext.LJI;
        if (c1523700pe1 != null) {
            c1524980pg5LJIIIIZZ = c1523700pe1.LJIIIIZZ();
        } else {
            c1524980pg5LJIIIIZZ = null;
        }
        if ((params instanceof C1524130pei) && (c1524210peq instanceof C1524210peq) && (abstractC1522570pcC instanceof C1523860peH)) {
            if (c1524980pg5LJIIIIZZ == null) {
                C1524030peY.LJ(c1524030peY, ArgusShouldInterceptResponseVerifyReason.STRATEGY_CONFIG_IS_NULL, null, 6);
                return;
            }
            WebResourceResponse webResourceResponse = c1524210peq.LIZIZ;
            if (webResourceResponse == null && (webResourceResponse = ((C1524130pei) params).LIZLLL) == null) {
                C1524030peY.LJFF(c1524030peY, ArgusShouldInterceptResponseVerifyReason.RESPONSE_IS_NULL_WHEN_INJECT_SCRIPT, null, 6);
                return;
            }
            C1524130pei c1524130pei = (C1524130pei) params;
            String string = c1524130pei.LIZJ.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "params.request.url.toString()");
            List<String> listLIZ = c1524980pg5LJIIIIZZ.LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                for (String str : listLIZ) {
                    CommonUtils.LIZ.getClass();
                    if (CommonUtils.LJ(string, str)) {
                        C1524030peY.LJFF(c1524030peY, ArgusShouldInterceptResponseVerifyReason.SHOULD_NOT_INJECT_SCRIPT, null, 6);
                        return;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (c1524980pg5LJIIIIZZ.LIZIZ()) {
                C1522380pbt c1522380pbt = ((C1523860peH) abstractC1522570pcC).LJIIJJI;
                String string2 = c1524130pei.LIZJ.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "params.request.url.toString()");
                c1522380pbt.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append('-');
                sb.append(UUID.randomUUID());
                String strRelease2 = StringBuilderCache.release(sb);
                c1522380pbt.LIZ.put(strRelease2, string2);
                C1525000pg7 c1525000pg7 = new C1525000pg7();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("var __bridgeAuthToken = \"");
                sb2.append(strRelease2);
                sb2.append("\";");
                c1525000pg7.LIZJ(StringBuilderCache.release(sb2));
                arrayList.add(c1525000pg7);
            }
            List<C1525000pg7> listLIZLLL = c1524980pg5LJIIIIZZ.LIZLLL();
            if (listLIZLLL != null) {
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
            if (responseHeaders != null && (setEntrySet = responseHeaders.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (StringsKt__StringsJVMKt.equals((String) ((Map.Entry) next).getKey(), "Content-Security-Policy", true)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                entry = (Map.Entry) next;
            } else {
                entry = null;
            }
            c1524030peY.LIZ("inject_scripts_count", String.valueOf(arrayList.size()));
            if (entry != null) {
                z = true;
            } else {
                z = false;
            }
            c1524030peY.LIZ("csp_header_exist", String.valueOf(z));
            c1524030peY.LIZ("enable_handle_csp", String.valueOf(c1524980pg5LJIIIIZZ.LIZJ()));
            if (entry == null) {
                C1524030peY.LJI(c1524030peY, ArgusShouldInterceptResponseVerifyReason.INJECT_SCRIPT_SUCCESS, null, new ALambdaS109S0400000_31(this, (WebMainFrameScriptInjectStrategyProvider) webResourceResponse, (WebResourceResponse) arrayList, (List<C1525000pg7>) c1524210peq, (AbstractC1523690pe0) 2), 6);
                return;
            }
            if (!c1524980pg5LJIIIIZZ.LIZJ()) {
                C1524030peY.LJFF(c1524030peY, ArgusShouldInterceptResponseVerifyReason.SKIP_INJECT_FOR_NOT_HANDLE_CSP, null, 6);
                return;
            }
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "cspHeader.value");
            String policyString = (String) value;
            Intrinsics.checkNotNullParameter(policyString, "policyString");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) policyString, new String[]{";"}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it3 = listSplit$default.iterator();
            while (it3.hasNext()) {
                arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it3.next()).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (((String) next2).length() > 0) {
                    arrayList3.add(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, ' ', 0, false, 6, (Object) null);
                if (iIndexOf$default == -1) {
                    c1524990pg6 = new C1524990pg6(str2, "");
                } else {
                    String strSubstring = str2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str2.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    c1524990pg6 = new C1524990pg6(strSubstring, strSubstring2);
                }
                arrayList4.add(c1524990pg6);
            }
            C1524970pg4 c1524970pg4 = new C1524970pg4(arrayList4);
            C1524990pg6 c1524990pg6LIZ = c1524970pg4.LIZ("script-src-elem");
            if (c1524990pg6LIZ == null && (c1524990pg6LIZ = c1524970pg4.LIZ("script-src")) == null && (c1524990pg6LIZ = c1524970pg4.LIZ("default-src")) == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            c1524030peY.LIZ("has_script_directive", String.valueOf(z2));
            if (c1524990pg6LIZ == null) {
                C1524030peY.LJI(c1524030peY, ArgusShouldInterceptResponseVerifyReason.INJECT_SCRIPT_SUCCESS_NO_SCRIPT_DIRECTIVE, null, new ALambdaS109S0400000_31(this, (WebMainFrameScriptInjectStrategyProvider) webResourceResponse, (WebResourceResponse) arrayList, (List<C1525000pg7>) c1524210peq, (AbstractC1523690pe0) 3), 6);
                return;
            }
            C1524990pg6 c1524990pg6LIZ2 = c1524970pg4.LIZ("script-src-elem");
            if (c1524990pg6LIZ2 == null && (c1524990pg6LIZ2 = c1524970pg4.LIZ("script-src")) == null) {
                c1524990pg6LIZ2 = c1524970pg4.LIZ("default-src");
            }
            if (c1524990pg6LIZ2 != null && StringsKt__StringsKt.contains$default((CharSequence) c1524990pg6LIZ2.LIZIZ, (CharSequence) "'unsafe-inline'", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) c1524990pg6LIZ2.LIZIZ, (CharSequence) "'sha256-", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) c1524990pg6LIZ2.LIZIZ, (CharSequence) "'sha384-", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) c1524990pg6LIZ2.LIZIZ, (CharSequence) "'sha512-", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) c1524990pg6LIZ2.LIZIZ, (CharSequence) "'nonce-", false, 2, (Object) null)) {
                C1524030peY.LJI(c1524030peY, ArgusShouldInterceptResponseVerifyReason.INJECT_SCRIPT_SUCCESS_UNSAFE_INLINE_ENABLE, null, new ALambdaS109S0400000_31(this, (WebMainFrameScriptInjectStrategyProvider) webResourceResponse, (WebResourceResponse) arrayList, (List<C1525000pg7>) c1524210peq, (AbstractC1523690pe0) 4), 6);
                return;
            }
            String str3 = c1524990pg6LIZ.LIZ;
            String str4 = c1524990pg6LIZ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str4);
            sb3.append(' ');
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                C1525000pg7 c1525000pg72 = (C1525000pg7) it6.next();
                String strLIZ = c1525000pg72.LIZ();
                if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
                    String strLIZIZ = c1525000pg72.LIZIZ();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bytes = strLIZIZ.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    String strEncodeToString = Base64.encodeToString(messageDigest.digest(bytes), 2);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("sha256-");
                    sb4.append(strEncodeToString);
                    strLIZ = StringBuilderCache.release(sb4);
                }
                arrayList5.add(strLIZ);
            }
            sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList5, " ", null, null, 0, null, (WebMainFrameScriptInjectStrategyProvider$getCSPHashText$2) new Function1<String, CharSequence>() { // from class: com.bytedance.ies.argus.strategy.provider.client.WebMainFrameScriptInjectStrategyProvider$getCSPHashText$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(String str5) {
                    String it7 = str5;
                    Intrinsics.checkNotNullParameter(it7, "it");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('\'');
                    sb5.append(it7);
                    sb5.append('\'');
                    return StringBuilderCache.release(sb5);
                }
            }, 30, null));
            String strRelease3 = StringBuilderCache.release(sb3);
            List<C1524990pg6> list = c1524970pg4.LIZ;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C1524990pg6 c1524990pg62 : list) {
                if (Intrinsics.areEqual(c1524990pg62.LIZ, str3)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c1524990pg62.LIZ);
                    sb5.append(' ');
                    sb5.append(strRelease3);
                    strRelease = StringBuilderCache.release(sb5);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(c1524990pg62.LIZ);
                    sb6.append(' ');
                    sb6.append(c1524990pg62.LIZIZ);
                    strRelease = StringBuilderCache.release(sb6);
                }
                arrayList6.add(strRelease);
            }
            C1524030peY.LJI(c1524030peY, ArgusShouldInterceptResponseVerifyReason.SCRIPT_INJECT_SUCCESS_WITH_HANDLE_CSP, null, new ALambdaS11S1500000_31(this, (WebMainFrameScriptInjectStrategyProvider) webResourceResponse, (WebResourceResponse) arrayList, (List<C1525000pg7>) entry, (Map.Entry<String, String>) CollectionsKt___CollectionsKt.joinToString$default(arrayList6, ";", null, null, 0, null, null, 62, null), (String) c1524210peq, (AbstractC1523690pe0) 1), 6);
            return;
        }
        C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.MISMATCH_PARAMS_TYPE, null, 6);
    }
}
