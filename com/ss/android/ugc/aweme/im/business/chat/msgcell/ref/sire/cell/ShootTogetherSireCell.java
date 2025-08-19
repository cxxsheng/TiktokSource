package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0FF8;
import X.C0MG1;
import X.C1702080uHj;
import X.C1853250yDY;
import X.C569610MFo;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class ShootTogetherSireCell extends AbstractC576280McB {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10500m = 0;
    public SmartImageView i;
    public DuxTextView j;
    public AvatarCollectionLayout k;
    public final HashSet<String> l;

    @Override // X.AbstractC576280McB
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        super.LJIILIIL();
    }

    @Override // X.AbstractC576280McB
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        SmartImageView smartImageView;
        DuxTextView duxTextView;
        super.LJFF();
        View view = this.d;
        AvatarCollectionLayout avatarCollectionLayout = null;
        if (view != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        } else {
            smartImageView = null;
        }
        this.i = smartImageView;
        View view2 = this.d;
        if (view2 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fdf);
        } else {
            duxTextView = null;
        }
        this.j = duxTextView;
        View view3 = this.d;
        if (view3 != null) {
            avatarCollectionLayout = (AvatarCollectionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bfw);
        }
        this.k = avatarCollectionLayout;
    }

    public final void LJIJJ(List list) {
        if (list != null && !list.isEmpty()) {
            AvatarCollectionLayout avatarCollectionLayout = this.k;
            if (avatarCollectionLayout != null) {
                C569610MFo c569610MFo = new C569610MFo();
                c569610MFo.LIZ = UExKt.LIZIZ(20);
                c569610MFo.LIZIZ = UExKt.LIZIZ(16);
                c569610MFo.LIZJ = UExKt.LIZIZ(2);
                c569610MFo.LIZLLL = 4;
                c569610MFo.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 8.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                c569610MFo.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                c569610MFo.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
                avatarCollectionLayout.LIZ(list, c569610MFo);
                avatarCollectionLayout.setVisibility(0);
                return;
            }
            return;
        }
        AvatarCollectionLayout avatarCollectionLayout2 = this.k;
        if (avatarCollectionLayout2 != null) {
            avatarCollectionLayout2.setVisibility(8);
        }
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        BaseContent refMsgContent;
        ShootTogetherContent shootTogetherContent;
        List<CollaboratePhotosUserInfo> userInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        RefMsgHint refMsgHint = this.g;
        ArrayList arrayList = null;
        if (refMsgHint != null) {
            refMsgContent = refMsgHint.getRefMsgContent();
        } else {
            refMsgContent = null;
        }
        if (refMsgContent instanceof ShootTogetherContent) {
            shootTogetherContent = (ShootTogetherContent) refMsgContent;
        } else {
            shootTogetherContent = null;
        }
        AvatarCollectionLayout avatarCollectionLayout = this.k;
        if (avatarCollectionLayout != null && avatarCollectionLayout.getVisibility() == 0 && this.l.contains(event.LIZ)) {
            this.l.remove(event.LIZ);
            if (shootTogetherContent != null && (userInfo = shootTogetherContent.getUserInfo()) != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : userInfo) {
                    if (hashSet.add(((CollaboratePhotosUserInfo) obj).getUid())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) it.next();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ShootTogetherSireCell-onUserUpdate";
                    arrayList3.add(IMUserRepository.LJIILJJIL(userRequestParam, null));
                }
                arrayList = arrayList3;
            }
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 168, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            LJIJJ(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootTogetherSireCell(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c67);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.l = new HashSet<>();
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        this.l.clear();
        C0MG1.LIZ(refMsgHint, this.e, new ALambdaS897S0100000_13(this, 373));
    }
}
