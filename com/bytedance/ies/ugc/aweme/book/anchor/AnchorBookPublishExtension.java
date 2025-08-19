package com.bytedance.ies.ugc.aweme.book.anchor;

import X.C1031880cql;
import X.C16YZ;
import X.C192340106l;
import X.C506210JmS;
import Y.AObjectS136S0300000_42;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAnchorExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorBookPublishExtension implements IAVPublishExtension<C1031880cql>, IAnchorExtension {
    public static final /* synthetic */ int f = 0;
    public C192340106l a;
    public ExtensionMisc b;
    public CommerceModel c;
    public AnchorPublishStruct d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(35));

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "AnchorImagePublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0cql] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final C1031880cql provideExtensionData() {
        return new Object() { // from class: X.0cql
        };
    }

    public final ExtensionMisc LIZIZ() {
        ExtensionMisc extensionMisc = this.b;
        if (extensionMisc != null) {
            return extensionMisc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        MutableLiveData<Boolean> anchorExtension = LIZIZ().getExtensionDataRepo().getAnchorExtension();
        Boolean bool = Boolean.FALSE;
        anchorExtension.setValue(bool);
        LIZIZ().getExtensionDataRepo().getBookAnchorShow().setValue(bool);
        C192340106l c192340106l = this.a;
        if (c192340106l == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c192340106l = null;
        }
        c192340106l.setVisibility(8);
    }

    public final CommerceModel LIZ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = LIZIZ().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        List<AnchorPublishStruct> anchorList;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = extensionMisc;
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        AnchorPublishStruct anchorPublishStruct = null;
        if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.BOOK.getTYPE()) {
                    anchorPublishStruct = next;
                    break;
                }
            }
            anchorPublishStruct = anchorPublishStruct;
        }
        this.d = anchorPublishStruct;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C192340106l c192340106l = new C192340106l(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c192340106l, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c192340106l.setGravity(16);
        c192340106l.setOrientation(0);
        c192340106l.setVisibility(8);
        c192340106l.r = this.d;
        c192340106l.setDrawableRight(R.drawable.__res_0x7f08345e);
        c192340106l.setTagText("");
        c192340106l.setSubtitle("");
        c192340106l.setLabelText("");
        c192340106l.setSingleLine(true);
        AnchorPublishStruct anchorPublishStruct2 = c192340106l.r;
        if (anchorPublishStruct2 != null) {
            c192340106l.setTitle(TextUtils.concat(c192340106l.getContext().getString(R.string.__res_0x7f1116e4), anchorPublishStruct2.getTitle()).toString());
            String strLJ = anchorPublishStruct2.LJ();
            if (strLJ != null) {
                if (Intrinsics.areEqual("star_order", anchorPublishStruct2.LIZJ())) {
                    c192340106l.setLabelText(strLJ);
                } else {
                    c192340106l.setSubtitle(strLJ);
                }
            }
            GenericDraweeHierarchy hierarchy = c192340106l.getLeftDrawableView().getHierarchy();
            anchorPublishStruct2.getType();
            hierarchy.setFailureImage(R.drawable.__res_0x7f0841b6);
            FrescoHelper.LJIIJJI(anchorPublishStruct2.LJI(), c192340106l.getLeftDrawableView());
            String strLJ2 = anchorPublishStruct2.LJ();
            if (strLJ2 != null) {
                c192340106l.setSubtitle(strLJ2);
            }
        }
        c192340106l.LIZJ();
        this.a = c192340106l;
        this.c = LIZ();
        refreshAnchorShow();
        extensionMisc.getExtensionDataRepo().getAnchorState().observe(component, new C506210JmS(new ALambdaS926S0100000_42(this, 105)));
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS136S0300000_42(this, contentType, extensionMisc, 0));
    }
}
