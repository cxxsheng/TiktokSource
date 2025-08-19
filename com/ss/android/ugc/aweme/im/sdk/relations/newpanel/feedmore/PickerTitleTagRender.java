package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore;

import X.C043U;
import X.C1046103wG;
import X.C1059303yO;
import X.C15NY;
import X.C1749060vVV;
import X.C1839400xrD;
import X.C1841960xvL;
import X.C1842120xvb;
import X.C1849310y7C;
import X.C1855070yGU;
import X.C20553215Nv;
import X.C2072607xR;
import X.C397650Fbk;
import X.InterfaceC1838620xpx;
import X.InterfaceC1861020yQ5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PickerTitleTagRender implements InterfaceC1838620xpx {
    public final String LIZ;
    public final boolean LIZIZ;
    public final C2072607xR LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TagType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TagType[] $VALUES;
        public static final TagType FRIEND;
        public static final TagType INCENTIVE;
        public static final TagType STREAK;
        public final int value;

        public static EnumEntries<TagType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TagType[] values() {
            return (TagType[]) $VALUES.clone();
        }

        static {
            TagType tagType = new TagType("FRIEND", 0, 1);
            FRIEND = tagType;
            TagType tagType2 = new TagType("STREAK", 1, 2);
            STREAK = tagType2;
            TagType tagType3 = new TagType("INCENTIVE", 2, 3);
            INCENTIVE = tagType3;
            TagType[] tagTypeArr = {tagType, tagType2, tagType3};
            $VALUES = tagTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
        }

        public static TagType valueOf(String str) {
            return (TagType) Enum.valueOf(TagType.class, str);
        }

        public TagType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC1838620xpx
    public final C2072607xR LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1838620xpx
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.InterfaceC1838620xpx
    public final List<C1749060vVV> LIZLLL(C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ArrayList arrayList = new ArrayList();
        Object obj = model.LIZJ;
        if ((obj instanceof IMUser) && IMCreateGroupPanelDataConfigExp.LIZ()) {
            arrayList.add(new C1749060vVV(TagType.FRIEND.getValue(), null));
        }
        arrayList.add(new C1749060vVV(TagType.STREAK.getValue(), null));
        if ((obj instanceof IMContact) && C1855070yGU.LIZIZ.ui().LJ((IMContact) obj) != null) {
            arrayList.add(new C1749060vVV(TagType.INCENTIVE.getValue(), null));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1838620xpx
    public final void LIZIZ(C1842120xvb c1842120xvb, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public PickerTitleTagRender(String location, boolean z) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = location;
        this.LIZIZ = z;
        this.LIZJ = new C2072607xR();
    }

    @Override // X.InterfaceC1838620xpx
    public final View LJ(Context context, C1749060vVV tagData, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = tagData.LIZ;
        if (i == TagType.FRIEND.getValue()) {
            return new C1059303yO(context);
        }
        if (i == TagType.STREAK.getValue()) {
            return new C043U(context);
        }
        if (i == TagType.INCENTIVE.getValue()) {
            return new C1046103wG(context);
        }
        return null;
    }

    @Override // X.InterfaceC1838620xpx
    public final void LJFF(View tagView, C1749060vVV tagData, C1842120xvb model) {
        IMContact iMContact;
        String strLIZIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = tagData.LIZ;
        if (i == TagType.FRIEND.getValue()) {
            C1059303yO c1059303yO = (C1059303yO) tagView;
            Object obj = model.LIZJ;
            if (obj instanceof IMUser) {
                C397650Fbk.LIZ((IMUser) obj, c1059303yO.b, false);
                return;
            }
            return;
        }
        if (i == TagType.STREAK.getValue()) {
            C043U c043u = (C043U) tagView;
            String location = this.LIZ;
            boolean z2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(location, "location");
            c043u.setVisibility(8);
            Object obj2 = model.LIZJ;
            if (!(obj2 instanceof IMContact) || (iMContact = (IMContact) obj2) == null || (strLIZIZ = C1841960xvL.LIZIZ(iMContact)) == null) {
                return;
            }
            if (c043u.b == null) {
                c043u.b = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            StreakUIConfigParams.Companion.getClass();
            C1849310y7C c1849310y7C = new C1849310y7C();
            c1849310y7C.LIZ.setIconWidth(14);
            c1849310y7C.LIZ.setIconHeight(18);
            c1849310y7C.LIZ.setIcon2TextMargin(2);
            c1849310y7C.LIZ.setTextSizeSp(14);
            c1849310y7C.LIZ.setRootViewLeftMargin(4);
            if (!z2 && !C1839400xrD.LIZIZ()) {
                z = false;
            } else {
                z = true;
            }
            c1849310y7C.LIZ.setAdaptLargeFontMode(z);
            c1849310y7C.LIZ.setStyleSuffix("_contact_select");
            C15NY c15ny = new C15NY((View) c043u, strLIZIZ, location, false, c1849310y7C.LIZ, 32);
            c043u.setVisibility(0);
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = c043u.b;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(0);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ52 = c043u.b;
            if (interfaceC1861020yQ52 == null) {
                return;
            }
            interfaceC1861020yQ52.LIZ(c15ny);
            return;
        }
        if (i != TagType.INCENTIVE.getValue()) {
            return;
        }
        C1046103wG c1046103wG = (C1046103wG) tagView;
        Object obj3 = model.LIZJ;
        if (obj3 instanceof IMContact) {
            AppImageUri appImageUriLJ = C1855070yGU.LIZIZ.ui().LJ((IMContact) obj3);
            if (appImageUriLJ != null) {
                SimpleDraweeView simpleDraweeView = c1046103wG.a;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                }
                ImFrescoHelper.LJJIIZ(c1046103wG.a, appImageUriLJ, "ContactSelectHighViewHolder");
                return;
            }
            SimpleDraweeView simpleDraweeView2 = c1046103wG.a;
            if (simpleDraweeView2 == null) {
                return;
            }
            simpleDraweeView2.setVisibility(8);
            return;
        }
        SimpleDraweeView simpleDraweeView3 = c1046103wG.a;
        if (simpleDraweeView3 == null) {
            return;
        }
        simpleDraweeView3.setVisibility(8);
    }
}
