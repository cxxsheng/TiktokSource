package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C1G59;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C739020Ss5;
import X.C763440TqN;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC738870Srq;
import X.InterfaceC739180SsL;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS287S0100000_17;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobHashTagNetworkApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class FlashMobStickerHashTagLogicComponent extends LogicComponent<InterfaceC738870Srq> implements InterfaceC738870Srq, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final ConcurrentHashMap<String, FlashMobHashTagResponse> f;
    public final Set<String> g;
    public final CompositeDisposable h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditDataDelegate x0() {
        return (IEditDataDelegate) this.d.getValue(this, i[1]);
    }

    public final InterfaceC739180SsL z0() {
        return (InterfaceC739180SsL) this.c.getValue(this, i[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.h.clear();
        this.f.clear();
        this.g.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobStickerHashTagLogicComponent.class, "flashMobStickerApi", "getFlashMobStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/flash_mob/FlashMobStickerEditApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashMobStickerHashTagLogicComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean A0() {
        FlashMobStickerModel flashMobStickerModel;
        FlashMobInfoStruct bizModel;
        C739020Ss5 value = z0().Kp0().getValue();
        if (value == null || (flashMobStickerModel = value.M) == null || (bizModel = flashMobStickerModel.getBizModel()) == null || bizModel.isForceBindHashtag() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        z0().Kp0().observe(this, new AObjectS287S0100000_17(this, 185));
        z0().a71().observe(this, new AObjectS287S0100000_17(this, 186));
    }

    public final void B0() {
        String text;
        List<TextExtraStruct> textExtra = x0().getShortVideoContext().getPublishModel().getTextExtra();
        if (textExtra.isEmpty() || (text = x0().getShortVideoContext().getPublishModel().getText()) == null) {
            return;
        }
        for (TextExtraStruct textExtraStruct : x0().getShortVideoContext().getPublishModel().getFlashMobTextExtra()) {
            textExtra.remove(textExtraStruct);
            String hashTagName = textExtraStruct.getHashTagName();
            if (hashTagName != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(hashTagName);
                text = StringsKt__StringsJVMKt.replaceFirst$default(text, StringBuilderCache.release(sb), "", false, 4, (Object) null);
            }
            C418520GMl tag = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FlashMobStickerHashTag:onRemoveFlashMobSticker] remove:");
            sb2.append(textExtraStruct.getHashTagName());
            sb2.append('.');
            StringBuilderCache.release(sb2);
            int i2 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
        x0().getShortVideoContext().getPublishModel().getFlashMobTextExtra().clear();
        C418520GMl tag2 = C418520GMl.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[FlashMobStickerHashTag:onRemoveFlashMobSticker] origin text:");
        sb3.append(x0().getShortVideoContext().getPublishModel().getText());
        sb3.append(", after remove hash tag:");
        sb3.append(text);
        sb3.append('.');
        StringBuilderCache.release(sb3);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag2, "tag");
        x0().getShortVideoContext().getPublishModel().setText(text);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C418520GMl tag = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerHashTag:onResume] prePage:");
        sb.append(x0().LJLLLL().LIZIZ());
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLIZIZ = x0().LJLLLL().LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ, "video_publish") && Intrinsics.areEqual(strLIZIZ, "infini_publish")) {
            String text = x0().getShortVideoContext().getPublishModel().getText();
            if (text == null) {
                text = "";
            }
            for (TextExtraStruct textExtraStruct : x0().getShortVideoContext().getPublishModel().getFlashMobTextExtra()) {
                String hashTagName = textExtraStruct.getHashTagName();
                if (hashTagName != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('#');
                    sb2.append(hashTagName);
                    String strRelease = StringBuilderCache.release(sb2);
                    if (!t0(text, strRelease)) {
                        this.g.add(strRelease);
                        C418520GMl tag2 = C418520GMl.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[FlashMobStickerHashTag:onResume] publish page delete hashtag:");
                        sb3.append(textExtraStruct.getHashTagName());
                        sb3.append('.');
                        StringBuilderCache.release(sb3);
                        Intrinsics.checkNotNullParameter(tag2, "tag");
                    } else {
                        this.g.remove(strRelease);
                    }
                }
            }
        }
    }

    public FlashMobStickerHashTagLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "FlashMobStickerHashTagLogicComponent";
        this.c = C680170QfM.LIZ(diContainer, InterfaceC739180SsL.class);
        this.d = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(397));
        this.f = new ConcurrentHashMap<>(4);
        this.g = new LinkedHashSet();
        this.h = new CompositeDisposable();
    }

    public final void D0(String str) {
        C418520GMl tag = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerHashTag:requestFlashMobHashTag] flash mob text:");
        sb.append(str);
        sb.append(" 开始请求");
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (A0()) {
            ConcurrentHashMap<String, FlashMobHashTagResponse> concurrentHashMap = this.f;
            FlashMobHashTagResponse flashMobHashTagResponse = new FlashMobHashTagResponse();
            flashMobHashTagResponse.LJJLIIJ();
            flashMobHashTagResponse.LJJLJ(CollectionsKt__CollectionsKt.mutableListOf(str));
            concurrentHashMap.put(str, flashMobHashTagResponse);
        }
        Disposable disposableSubscribe = ((FlashMobHashTagNetworkApi.Api) ((FlashMobHashTagNetworkApi) this.e.getValue()).LIZ.getValue()).fetchFlashMobHashTag(str).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS142S1100000_17(str, this, 64), 39), new AConsumerS104S0100000_17(new ALambdaS142S1100000_17(this, str, 65), 39));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.h.add(disposableSubscribe);
    }

    @Override // X.InterfaceC738870Srq
    public final void lv0(IEditDataDelegate editData) {
        FlashMobStickerModel flashMobStickerModel;
        FlashMobInfoStruct bizModel;
        String str;
        FlashMobHashTagResponse flashMobHashTagResponse;
        List<String> listLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(editData, "editData");
        C739020Ss5 value = z0().Kp0().getValue();
        if (value != null && (flashMobStickerModel = value.M) != null && (bizModel = flashMobStickerModel.getBizModel()) != null && (str = bizModel.text) != null && (flashMobHashTagResponse = this.f.get(str)) != null && (listLJJLIIIJLLLLLLLZ = flashMobHashTagResponse.LJJLIIIJLLLLLLLZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : listLJJLIIIJLLLLLLLZ) {
                Set<String> set = this.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str2);
                sb.append(' ');
                if (set.contains(StringBuilderCache.release(sb))) {
                    C418520GMl tag = C418520GMl.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[FlashMobStickerHashTag:findCanAddHashTag] excludeHashTag contains:#");
                    sb2.append(str2);
                    sb2.append('.');
                    StringBuilderCache.release(sb2);
                    int i2 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                } else {
                    C418520GMl tag2 = C418520GMl.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[FlashMobStickerHashTag:findCanAddHashTag] find hash tag add #");
                    sb3.append(str2);
                    sb3.append('.');
                    StringBuilderCache.release(sb3);
                    int i3 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag2, "tag");
                    arrayList.add(str2);
                }
            }
            C418520GMl tag3 = C418520GMl.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[FlashMobStickerHashTag:findCanAddHashTag] result list :");
            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(329), 31, null));
            StringBuilderCache.release(sb4);
            int i4 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag3, "tag");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                String text = editData.getShortVideoContext().getPublishModel().getText();
                List<TextExtraStruct> textExtra = editData.getShortVideoContext().getPublishModel().getTextExtra();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append('#');
                sb5.append(str3);
                sb5.append(' ');
                String strRelease = StringBuilderCache.release(sb5);
                if (text != null && text.length() != 0) {
                    if (!t0(text, strRelease)) {
                        TextExtraStruct textExtraStructU0 = u0(text, str3);
                        x0().getShortVideoContext().getPublishModel().getFlashMobTextExtra().add(textExtraStructU0);
                        textExtra.add(textExtraStructU0);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(text);
                        sb6.append(strRelease);
                        text = StringBuilderCache.release(sb6);
                    }
                } else {
                    TextExtraStruct textExtraStructU02 = u0(text, str3);
                    x0().getShortVideoContext().getPublishModel().getFlashMobTextExtra().add(textExtraStructU02);
                    textExtra.add(textExtraStructU02);
                    text = strRelease;
                }
                C418520GMl tag4 = C418520GMl.LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[FlashMobStickerHashTag:addHashTag] res:");
                sb7.append(text);
                sb7.append(", originText:");
                sb7.append(editData.getShortVideoContext().getPublishModel().getText());
                sb7.append('.');
                StringBuilderCache.release(sb7);
                Intrinsics.checkNotNullParameter(tag4, "tag");
                if (!Intrinsics.areEqual(text, editData.getShortVideoContext().getPublishModel().getText())) {
                    editData.getShortVideoContext().getPublishModel().setText(text);
                }
            }
        }
    }

    public final void s0(String str, FlashMobHashTagResponse flashMobHashTagResponse) {
        List<String> listLJJLIIIJLLLLLLLZ;
        List<String> listLJJLIIIJLLLLLLLZ2;
        List<String> listLJJLIIIJLLLLLLLZ3;
        FlashMobHashTagResponse flashMobHashTagResponse2;
        List<String> listLJJLIIIJLLLLLLLZ4;
        if (A0()) {
            if (flashMobHashTagResponse != null && flashMobHashTagResponse.LJJLIIIJLJLI() && (listLJJLIIIJLLLLLLLZ2 = flashMobHashTagResponse.LJJLIIIJLLLLLLLZ()) != null && !listLJJLIIIJLLLLLLLZ2.isEmpty() && (listLJJLIIIJLLLLLLLZ3 = flashMobHashTagResponse.LJJLIIIJLLLLLLLZ()) != null) {
                for (String str2 : listLJJLIIIJLLLLLLLZ3) {
                    if (!TextUtils.equals(str2, str) && (flashMobHashTagResponse2 = this.f.get(str)) != null && (listLJJLIIIJLLLLLLLZ4 = flashMobHashTagResponse2.LJJLIIIJLLLLLLLZ()) != null) {
                        listLJJLIIIJLLLLLLLZ4.add(str2);
                    }
                }
                return;
            }
            return;
        }
        if (flashMobHashTagResponse != null && flashMobHashTagResponse.LJJLIIIJLJLI() && (listLJJLIIIJLLLLLLLZ = flashMobHashTagResponse.LJJLIIIJLLLLLLLZ()) != null && !listLJJLIIIJLLLLLLLZ.isEmpty()) {
            this.f.put(str, flashMobHashTagResponse);
        }
    }

    public final TextExtraStruct u0(String str, String str2) {
        int length;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(str2);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        int length2 = strRelease.length() + length;
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setType(1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(' ');
        String strRelease2 = StringBuilderCache.release(sb2);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strRelease2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        textExtraStruct.setHashTagName(lowerCase);
        textExtraStruct.setStart(length);
        textExtraStruct.setEnd(length2);
        return textExtraStruct;
    }

    public final boolean t0(String str, String str2) {
        if (str.length() == 0) {
            return false;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) str2).toString();
        ArrayList<String> arrayListLIZIZ = C763440TqN.LIZIZ(str);
        Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getHashTagList(...)");
        Iterator<String> it = arrayListLIZIZ.iterator();
        int length = 0;
        while (it.hasNext()) {
            String next = it.next();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, next, length, false, 4, (Object) null);
            if (iIndexOf$default >= 0) {
                if (iIndexOf$default == StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, length, false, 4, (Object) null) || Intrinsics.areEqual(string, next)) {
                    return true;
                }
                length = iIndexOf$default + next.length();
            }
        }
        for (TextExtraStruct textExtraStruct : x0().getShortVideoContext().getPublishModel().getTextExtra()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(textExtraStruct.getHashTagName());
            if (TextUtils.equals(StringBuilderCache.release(sb), string)) {
                return true;
            }
        }
        return false;
    }
}
