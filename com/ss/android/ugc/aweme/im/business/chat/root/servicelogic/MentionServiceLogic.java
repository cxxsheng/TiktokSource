package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1717500ugb;
import X.C1729700v0H;
import X.C1745020vOz;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class MentionServiceLogic extends RipsServiceLogic implements IMentionApi {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Lazy c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi
    public final void removeMentionText(IMMember iMMember) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi
    public final void removeMentionText(AtCollectionType atCollectionType) {
    }

    public final InputDrawerApi LJIIZILJ() {
        return (InputDrawerApi) this.e.getValue(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MentionServiceLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MentionServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi
    public final void mentionIfNeed(IMMember iMMember) {
        LinkedHashMap linkedHashMap;
        if (iMMember instanceof SingleChatAIMember) {
            linkedHashMap = new LinkedHashMap();
            PetAIMsgAtUtil.LIZIZ(linkedHashMap);
        } else {
            linkedHashMap = null;
        }
        addMentionText(iMMember, linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 678));
        this.d = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.e = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi
    public final void addMentionText(IMMember iMMember, Map<String, String> map) {
        if (iMMember != null) {
            String strLJI = C1729700v0H.LJI(iMMember, ((SessionInfo) this.c.getValue()).getConversationId());
            LJIILLIIL(strLJI, new ALambdaS99S1300000_34(this, (MentionServiceLogic) strLJI, (String) iMMember, (IMMember) map, (Map<String, String>) 3));
        }
    }

    public final void LJIILLIIL(String str, Function0<Unit> function0) {
        int length;
        C1717500ugb value;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((PanelApi) this.d.getValue(this, f[0])).switchPanel(-2, "addMentionWithCheck", false);
        LiveData<C1717500ugb> exposureState = LJIIZILJ().getExposureState();
        if (exposureState != null && (value = exposureState.getValue()) != null && (str2 = value.LIZ) != null) {
            length = str2.length();
        } else {
            length = 0;
        }
        if (length + str.length() > Constants.LIZIZ) {
            C1745020vOz.LIZIZ((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f11442a, 0, 12);
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionApi
    public final void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(atCollectionType, "atCollectionType");
        LJIILLIIL(atCollectionType.getTitle(), new ALambdaS99S1300000_34((Map) map, (Map<String, String>) this, (MentionServiceLogic) str, (String) atCollectionType, (AtCollectionType) 4));
    }
}
