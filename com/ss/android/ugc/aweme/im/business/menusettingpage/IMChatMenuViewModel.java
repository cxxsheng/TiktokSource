package com.ss.android.ugc.aweme.im.business.menusettingpage;

import X.C1008460cEz;
import X.C1726380uuv;
import X.C1726410uuy;
import X.C1750380vXd;
import Y.ACallableS421S0100000_34;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.MenuApi;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMChatMenuViewModel extends ViewModel implements WeakHandler.IHandler {
    public boolean c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 698));
    public final List<C1726380uuv> b = new ArrayList();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(439));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(544));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(545));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(438));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(543));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(547));
    public List<C1726380uuv> j = new ArrayList();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(546));

    public final MutableLiveData<C1726410uuy> Zk1() {
        return (MutableLiveData) this.d.getValue();
    }

    public final MutableLiveData<Boolean> bl1() {
        return (MutableLiveData) this.e.getValue();
    }

    public final void al1() {
        ((LiveData) this.i.getValue()).setValue(Boolean.TRUE);
        ((LiveData) this.f.getValue()).setValue(Boolean.FALSE);
        Handler handler = (Handler) this.a.getValue();
        ImApi imApi = C1750380vXd.LIZ;
        C1008460cEz.LIZIZ().LIZ(handler, new Callable() { // from class: X.0uqW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return MenuApi.CC.getAPI().getMenuList().get();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ImApiUtil$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    return null;
                }
            }
        }, 1);
    }

    public final void el1() {
        List<C1726380uuv> listLIZ;
        Handler handler = (Handler) this.a.getValue();
        C1726410uuy value = Zk1().getValue();
        if (value != null) {
            listLIZ = value.LIZ();
        } else {
            listLIZ = null;
        }
        ImApi imApi = C1750380vXd.LIZ;
        C1008460cEz.LIZIZ().LIZ(handler, new ACallableS421S0100000_34(listLIZ, (List<AudioEmoji>) 46), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel.Yk1():void");
    }

    public final void dl1(List<C1726380uuv> list) {
        ((LiveData) this.g.getValue()).setValue(gl1(list));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r8) {
        /*
            r7 = this;
            kotlin.Lazy r0 = r7.i
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            r4 = 0
            if (r8 == 0) goto L2d
            java.lang.Object r0 = r8.obj
        L12:
            boolean r0 = r0 instanceof java.lang.Exception
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r8.obj
            java.lang.String r0 = r0.toString()
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            kotlin.Lazy r0 = r7.f
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
        L2d:
            r0 = r4
            goto L12
        L2f:
            if (r8 == 0) goto Lcd
            int r0 = r8.what
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = 0
            if (r2 == 0) goto Lcd
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L96
            java.lang.Object r6 = r8.obj
            boolean r0 = r6 instanceof X.C1726410uuy
            if (r0 == 0) goto L88
            X.0uuy r6 = (X.C1726410uuy) r6
            if (r6 == 0) goto L88
            java.util.List r0 = r6.LIZ()
            if (r0 == 0) goto L7e
            java.util.List r0 = r6.LIZ()     // Catch: java.lang.Exception -> L6d
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r0)     // Catch: java.lang.Exception -> L6d
            X.0uv7 r0 = new X.0uv7     // Catch: java.lang.Exception -> L6d
            r0.<init>()     // Catch: java.lang.Exception -> L6d
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L6d
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJFF(r1, r0)     // Catch: java.lang.Exception -> L6d
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L80
            r7.j = r0     // Catch: java.lang.Exception -> L6d
            goto L80
        L6d:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.bu.menusettingpage.imc29"
            java.lang.String r0 = "hlires1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            r0 = 14
            X.C559630LqQ.LJI(r5, r3, r3, r0)
        L7e:
            if (r6 == 0) goto L88
        L80:
            androidx.lifecycle.MutableLiveData r0 = r7.Zk1()
            r0.setValue(r6)
            return
        L88:
            kotlin.Lazy r0 = r7.f
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
        L96:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto Lcd
            java.lang.Object r1 = r8.obj
            boolean r0 = r1 instanceof X.C1726510uv8
            if (r0 == 0) goto Lc1
            X.0uv8 r1 = (X.C1726510uv8) r1
            if (r1 == 0) goto Lc2
            java.lang.String r0 = r1.LIZ()
        Lab:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            r2 = 12
            if (r0 == 0) goto Lc4
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            if (r1 == 0) goto Lbd
            java.lang.String r4 = r1.LIZ()
        Lbd:
            X.C1745020vOz.LJIIIIZZ(r0, r4, r3, r2)
            return
        Lc1:
            r1 = r4
        Lc2:
            r0 = r4
            goto Lab
        Lc4:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = "已保存"
            X.C1745020vOz.LJIIIIZZ(r1, r0, r3, r2)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel.handleMsg(android.os.Message):void");
    }

    public final List<C1726380uuv> gl1(List<C1726380uuv> list) {
        List<Integer> listLIZIZ;
        int size;
        int i;
        boolean z;
        int size2;
        int i2;
        List<C1726380uuv> listLJ;
        boolean z2;
        C1726410uuy value;
        MutableLiveData<C1726410uuy> mutableLiveDataZk1 = Zk1();
        if (mutableLiveDataZk1 != null && (value = mutableLiveDataZk1.getValue()) != null) {
            listLIZIZ = value.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (list != null) {
            i = 0;
            for (C1726380uuv c1726380uuv : list) {
                C1726380uuv c1726380uuv2 = new C1726380uuv();
                c1726380uuv2.LJIIIIZZ = Integer.valueOf(AddType.SWAP.getType());
                arrayList.add(c1726380uuv2);
                c1726380uuv.LJIIIIZZ = Integer.valueOf(AddType.SHOW_MENU.getType());
                c1726380uuv.LJIIIZ = i;
                if (listLIZIZ != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, c1726380uuv.LIZLLL())) {
                    z = true;
                } else {
                    z = false;
                }
                c1726380uuv.LJIIJJI = z;
                c1726380uuv.LJIILIIL = size;
                arrayList.add(c1726380uuv);
                List<C1726380uuv> listLJ2 = c1726380uuv.LJ();
                if (listLJ2 != null) {
                    size2 = listLJ2.size();
                } else {
                    size2 = 0;
                }
                List<C1726380uuv> listLJ3 = c1726380uuv.LJ();
                if (listLJ3 != null) {
                    i2 = 0;
                    for (C1726380uuv c1726380uuv3 : listLJ3) {
                        c1726380uuv3.LJIIIIZZ = Integer.valueOf(AddType.SHOW_SUB_MENU.getType());
                        c1726380uuv3.LJIIIZ = i;
                        c1726380uuv3.LJIIJ = i2;
                        c1726380uuv3.LJIIL = size2;
                        if (listLIZIZ != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, c1726380uuv3.LIZLLL())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1726380uuv3.LJIIJJI = z2;
                        arrayList.add(c1726380uuv3);
                        i2++;
                    }
                } else {
                    i2 = 0;
                }
                Integer numLIZLLL = c1726380uuv.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 1 && ((listLJ = c1726380uuv.LJ()) == null || listLJ.size() < 5)) {
                    C1726380uuv c1726380uuv4 = new C1726380uuv();
                    c1726380uuv4.LJIIIIZZ = Integer.valueOf(AddType.SUB_MENU.getType());
                    c1726380uuv4.LJIIIZ = i;
                    c1726380uuv4.LJIIJ = i2;
                    c1726380uuv4.LJIIJJI = true;
                    arrayList.add(c1726380uuv4);
                }
                i++;
            }
            if (list.size() < 3) {
            }
            C1726380uuv c1726380uuv5 = new C1726380uuv();
            c1726380uuv5.LJIIIIZZ = Integer.valueOf(AddType.SWAP.getType());
            arrayList.add(c1726380uuv5);
            return arrayList;
        }
        i = 0;
        C1726380uuv c1726380uuv6 = new C1726380uuv();
        c1726380uuv6.LJIIIIZZ = Integer.valueOf(AddType.MENU.getType());
        c1726380uuv6.LJIIIZ = i;
        c1726380uuv6.LJIIJJI = true;
        arrayList.add(c1726380uuv6);
        C1726380uuv c1726380uuv52 = new C1726380uuv();
        c1726380uuv52.LJIIIIZZ = Integer.valueOf(AddType.SWAP.getType());
        arrayList.add(c1726380uuv52);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List cl1(java.util.List r7, boolean r8) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r7 = r7.iterator()
        Le:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r6 = r7.next()
            X.0uuv r6 = (X.C1726380uuv) r6
            java.lang.Integer r2 = r6.LJIIIIZZ
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.SHOW_MENU
            int r1 = r0.getType()
            if (r2 == 0) goto L37
            int r0 = r2.intValue()
            if (r0 != r1) goto L37
            java.util.List r0 = r6.LJ()
            if (r0 == 0) goto L33
            r0.clear()
        L33:
            r3.add(r6)
            goto Le
        L37:
            java.lang.Integer r2 = r6.LJIIIIZZ
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.SHOW_SUB_MENU
            int r1 = r0.getType()
            if (r2 == 0) goto Le
            int r0 = r2.intValue()
            if (r0 != r1) goto Le
            boolean r0 = r3.isEmpty()
            r5 = 0
            if (r0 == 0) goto L51
            if (r8 == 0) goto L51
            return r5
        L51:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r3)
            X.0uuv r4 = (X.C1726380uuv) r4
            if (r4 == 0) goto L72
            java.util.List r0 = r4.LJ()
            if (r0 != 0) goto L84
            if (r4 == 0) goto L72
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.LJII(r0)
        L69:
            java.util.List r0 = r4.LJ()
            if (r0 == 0) goto L72
            r0.add(r6)
        L72:
            if (r4 == 0) goto L87
            java.util.List r0 = r4.LJ()
            if (r0 == 0) goto L87
            int r1 = r0.size()
            r0 = 5
            if (r1 <= r0) goto L87
            if (r8 == 0) goto Le
            return r5
        L84:
            if (r4 == 0) goto L72
            goto L69
        L87:
            if (r8 == 0) goto Le
            java.lang.Integer r2 = r4.LIZLLL()
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuItemType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuItemType.SUB_MENU
            int r1 = r0.getType()
            if (r2 == 0) goto L9b
            int r0 = r2.intValue()
            if (r0 == r1) goto Le
        L9b:
            java.util.List r0 = r4.LJ()
            if (r0 == 0) goto Le
            int r0 = r0.size()
            if (r0 <= 0) goto Le
            return r5
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel.cl1(java.util.List, boolean):java.util.List");
    }

    public final void fl1(int i, int i2, List menuItemList) {
        Intrinsics.checkNotNullParameter(menuItemList, "menuItemList");
        if (i >= i2) {
            int i3 = i2 + 1;
            if (i3 <= i) {
                while (true) {
                    int i4 = i - 1;
                    Collections.swap(menuItemList, i, i4);
                    if (i == i3) {
                        break;
                    } else {
                        i = i4;
                    }
                }
            }
        } else {
            while (i < i2) {
                int i5 = i + 1;
                Collections.swap(menuItemList, i, i5);
                i = i5;
            }
        }
        List<C1726380uuv> listCl1 = cl1(menuItemList, false);
        if (listCl1 != null) {
            Iterator it = ((ArrayList) listCl1).iterator();
            int i6 = 0;
            while (it.hasNext()) {
                C1726380uuv c1726380uuv = (C1726380uuv) it.next();
                c1726380uuv.LJIIIZ = i6;
                List<C1726380uuv> listLJ = c1726380uuv.LJ();
                if (listLJ != null) {
                    int i7 = 0;
                    for (C1726380uuv c1726380uuv2 : listLJ) {
                        c1726380uuv2.LJIIIZ = i6;
                        c1726380uuv2.LJIIJ = i7;
                        i7++;
                    }
                }
                i6++;
            }
        }
        C1726410uuy value = Zk1().getValue();
        if (value != null) {
            value.LIZJ(listCl1);
        }
        Yk1();
    }
}
