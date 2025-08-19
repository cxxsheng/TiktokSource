package com.ss.android.ugc.aweme.commercialize.egg.impl.service;

import X.C0Z0Q;
import X.C199L;
import X.C199M;
import X.C199N;
import X.C199O;
import X.C215304197r;
import X.InterfaceC215305197s;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.CommerceEggLayout;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.EasterEggActivityV3;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService;
import com.ss.android.ugc.aweme.feed.model.EditHint;
import com.ss.android.ugc.aweme.feed.model.ItemCommentEggData;
import com.ss.android.ugc.aweme.feed.model.ItemCommentEggGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes40.dex */
public final class CommerceEggServiceImpl implements ICommerceEggService {
    public static volatile CommerceEggServiceImpl LIZ;

    public static CommerceEggServiceImpl LJIIJ() {
        if (LIZ == null) {
            synchronized (CommerceEggServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommerceEggServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final C0Z0Q LJ() {
        return new C0Z0Q();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LJI() {
        C199M.LIZLLL = null;
        C199M.LIZJ = null;
        C199M.LJFF = false;
        C199M.LJII = 0;
        C199M.LJI = null;
    }

    public static ICommerceEggService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceEggService.class, false);
        if (serviceFromMap != null) {
            return (ICommerceEggService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LJFF() {
        int[] iArr;
        List<? extends EditHint> list = C199M.LIZLLL;
        if (list != null) {
            if (C199M.LJFF) {
                if (C199M.LJII > 0 && (iArr = C199M.LJI) != null) {
                    int iNextInt = Random.Default.nextInt(C199M.LJII) + 1;
                    int length = iArr.length - 1;
                    int i = 0;
                    while (i < length) {
                        int i2 = ((length - i) / 2) + i;
                        if (iArr[i2] < iNextInt) {
                            i = i2 + 1;
                        } else {
                            length = i2;
                        }
                    }
                    if (i != -1) {
                        if (i < list.size()) {
                            list.get(i).getHint();
                            return;
                        }
                        return;
                    }
                }
                C199M.LIZ(list);
                return;
            }
            C199M.LIZ(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final C199O LIZJ(ViewStub view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return LJIIIIZZ(view, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.199O] */
    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final C199O LJIIIIZZ(final ViewStub view, final Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new InterfaceC215305197s(view, function0) { // from class: X.199O
            public final ViewStub LIZ;
            public final Function0<Fragment> LIZIZ;
            public CommerceEggLayout LIZJ;
            public C1899650zQO LIZLLL;
            public C215341199c LJ;
            public C199Q LJFF;
            public String LJI;

            @Override // X.InterfaceC215305197s
            public final void clear() {
                String type = this.LJI;
                Intrinsics.checkNotNullParameter(type, "type");
                if (Intrinsics.areEqual(type, "like")) {
                    C199M.LIZ = null;
                } else if (Intrinsics.areEqual(type, "search")) {
                    C199M.LIZIZ = null;
                }
                C1899650zQO c1899650zQO = this.LIZLLL;
                if (c1899650zQO != null) {
                    c1899650zQO.LIZLLL();
                }
                C215341199c c215341199c = this.LJ;
                if (c215341199c != null) {
                    c215341199c.LIZLLL();
                }
                C199Q c199q = this.LJFF;
                if (c199q != null) {
                    c199q.LIZLLL();
                }
                CommerceEggLayout commerceEggLayout = this.LIZJ;
                if (commerceEggLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(commerceEggLayout);
                    commerceEggLayout.setVisibility(8);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0140  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x017c A[PHI: r0
              0x017c: PHI (r0v32 X.0zQP) = (r0v31 X.0zQP), (r0v37 X.0zQP) binds: [B:86:0x0170, B:88:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:92:0x018c  */
            @Override // X.InterfaceC215305197s
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C199R r7) {
                /*
                    Method dump skipped, instructions count: 412
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C199O.LIZ(X.199R):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(view, "eggViewStub");
                this.LIZ = view;
                this.LIZIZ = function0;
                this.LJI = "";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LIZIZ(C199L c199l, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!TextUtils.isEmpty(c199l.LIZIZ) && !TextUtils.isEmpty(c199l.LIZ)) {
            if (Intrinsics.areEqual(type, "like")) {
                if (c199l.LJII) {
                    C199N.LIZIZ(c199l);
                }
                C199M.LIZ = c199l;
            } else {
                if (!Intrinsics.areEqual(type, "search")) {
                    return;
                }
                if (c199l.LJII) {
                    C199N.LIZIZ(c199l);
                }
                C199M.LIZIZ = c199l;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LIZLLL(Context context, EasterEggPageParams pageParams, int i) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        if (context == null) {
            return;
        }
        if (i == -1) {
            Intent intent = new Intent(context, (Class<?>) EasterEggActivityV3.class);
            intent.putExtra("pageParams", pageParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            if (!(context instanceof Activity)) {
                return;
            }
            Activity activity = (Activity) context;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intent intent2 = new Intent(activity, (Class<?>) EasterEggActivityV3.class);
            intent2.putExtra("pageParams", pageParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, i);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.feed.model.ItemCommentEggData, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService
    public final void LIZ(String str, String str2, ItemCommentEggGroup itemCommentEggGroup) {
        List<? extends EditHint> list;
        boolean z;
        String[] strArr;
        String str3;
        List<ItemCommentEggData> commentEggData = itemCommentEggGroup.getCommentEggData();
        if (commentEggData != null) {
            ArrayList arrayList = new ArrayList();
            for (ItemCommentEggData itemCommentEggData : commentEggData) {
                if (itemCommentEggData != 0 && (itemCommentEggGroup.getCommentEggsType() != 1 || !TextUtils.isEmpty(itemCommentEggGroup.getCommentEggsRegex()))) {
                    if (itemCommentEggGroup.getCommentEggsType() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        strArr = new String[]{itemCommentEggData.getEggId(), itemCommentEggData.getFileType(), itemCommentEggData.getMaterialUrl()};
                    } else {
                        strArr = new String[]{itemCommentEggData.getEggId(), itemCommentEggData.getFileType(), itemCommentEggData.getMaterialUrl(), itemCommentEggData.getRegex()};
                    }
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (!TextUtils.isEmpty(strArr[i])) {
                                i++;
                            }
                        } else {
                            C215304197r c215304197r = new C215304197r();
                            Intrinsics.checkNotNull(itemCommentEggData);
                            c215304197r.LIZ = itemCommentEggData;
                            c215304197r.LIZIZ = true;
                            String str4 = "";
                            if (str == null) {
                                str3 = "";
                            } else {
                                str3 = str;
                            }
                            c215304197r.LJ = str3;
                            if (str2 != null) {
                                str4 = str2;
                            }
                            c215304197r.LJFF = str4;
                            C199L c199l = new C199L(c215304197r);
                            arrayList.add(c199l);
                            C199N.LIZIZ(c199l);
                        }
                    }
                }
            }
            C199M.LIZJ = arrayList;
        }
        C199M.LIZLLL = itemCommentEggGroup.getEditintist();
        C199M.LJFF = itemCommentEggGroup.isRandomHint();
        if (itemCommentEggGroup.getCommentEggsType() == 1) {
            C199M.LJ = itemCommentEggGroup.getCommentEggsRegex();
        }
        if (C199M.LJFF && (list = C199M.LIZLLL) != null && !list.isEmpty()) {
            int[] iArr = new int[list.size()];
            C199M.LJI = iArr;
            int weight = list.get(0).getWeight();
            iArr[0] = weight;
            C199M.LJII = weight;
            int size = list.size();
            for (int i2 = 1; i2 < size; i2++) {
                iArr[i2] = iArr[i2 - 1] + list.get(i2).getWeight();
                C199M.LJII += list.get(i2).getWeight();
            }
        }
    }
}
