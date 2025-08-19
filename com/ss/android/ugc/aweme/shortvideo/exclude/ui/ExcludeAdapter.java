package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.AbstractC1367260lZh;
import X.C054U;
import X.C05M4;
import X.C1247304nc;
import X.C765500Tth;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ExcludeAdapter extends AbstractC1367260lZh<Object> {
    public final Fragment o;
    public final String p;
    public final Function3<Integer, User, Boolean, Unit> q;
    public final Function3<Integer, Integer, Boolean, Unit> r;

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        if (this.f3277m.get(i) instanceof C05M4) {
            return 10001;
        }
        return BuildConfig.VERSION_CODE;
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (i == 10001) {
            return new C054U(this.o, viewGroup, new ALambdaS991S0100000_2(this, 9));
        }
        return new C1247304nc(this.o, viewGroup, new ALambdaS991S0100000_2(this, 10));
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String shortId;
        int i2;
        String strRelease;
        String uid;
        boolean zContainsAll;
        String secUid;
        String secUid2;
        Object obj = this.f3277m.get(i);
        boolean z = false;
        if ((obj instanceof C05M4) && (viewHolder instanceof C054U)) {
            C054U c054u = (C054U) viewHolder;
            C05M4 c05m4 = (C05M4) obj;
            if (c05m4 != null) {
                c054u.a = c05m4;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c054u.itemView, R.id.mqg);
                if (CollectionUtils.isEmpty(c054u.c.e)) {
                    zContainsAll = false;
                } else {
                    List<User> list = c054u.b.a;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        User user = (User) it.next();
                        if (user != null) {
                            secUid2 = user.getSecUid();
                        } else {
                            secUid2 = null;
                        }
                        arrayList.add(secUid2);
                    }
                    List<User> list2 = c054u.c.e;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = ((ArrayList) list2).iterator();
                    while (it2.hasNext()) {
                        User user2 = (User) it2.next();
                        if (user2 != null) {
                            secUid = user2.getSecUid();
                        } else {
                            secUid = null;
                        }
                        arrayList2.add(secUid);
                    }
                    zContainsAll = arrayList.containsAll(arrayList2);
                }
                imageView.setSelected(zContainsAll);
                if (c05m4.LIZIZ == 0) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c054u.itemView, R.id.mqg)).setVisibility(0);
                } else {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c054u.itemView, R.id.mqg)).setVisibility(8);
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c054u.itemView, R.id._1_d_res_0x7f0ab778)).setText(c05m4.LIZ);
                return;
            }
            c054u.getClass();
            return;
        }
        if (!(obj instanceof User) || !(viewHolder instanceof C1247304nc)) {
            return;
        }
        C1247304nc c1247304nc = (C1247304nc) viewHolder;
        User user3 = (User) obj;
        String enterFrom = this.p;
        c1247304nc.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (user3 == null) {
            return;
        }
        c1247304nc.b = user3;
        AVFrescoHelper.bindImage((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.iv_avatar), user3.getAvatarThumb());
        String str = "";
        if (Intrinsics.areEqual(enterFrom, "list")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id._25h_res_0x7f0abd02).setVisibility(8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.tv_title)).setText(UserNameUtils.LIZIZ(user3, ""));
            if (UserNameUtils.LIZLLL(user3).length() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.yb6).setVisibility(0);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.yb6);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("名字：");
                sb.append(user3.getNickname());
                textView.setText(StringBuilderCache.release(sb));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.yb6).setVisibility(8);
            }
        } else if (Intrinsics.areEqual(enterFrom, "search")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.yb6).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.tv_title)).setText(UserNameUtils.LIZIZ(user3, ""));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.yb6);
            Context contextLIZIZ = C765500Tth.LIZIZ();
            Object[] objArr = new Object[1];
            String uniqueId = user3.getUniqueId();
            if (uniqueId != null && uniqueId.length() != 0) {
                shortId = user3.getUniqueId();
            } else {
                shortId = user3.getShortId();
            }
            objArr[0] = shortId;
            textView2.setText(contextLIZIZ.getString(R.string.__res_0x7f110ac3, objArr));
            if (PublishPermissionUtilsKt.LIZLLL(user3)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id._25h_res_0x7f0abd02).setVisibility(8);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id._25h_res_0x7f0abd02).setVisibility(0);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id._25h_res_0x7f0abd02);
                if (user3.getFollowStatus() == 2) {
                    i2 = R.string.__res_0x7f117211;
                } else if (user3.getFollowerStatus() == 1) {
                    i2 = R.string.__res_0x7f1132a4;
                } else if (user3.getFollowStatus() == 1) {
                    i2 = R.string.__res_0x7f11314f;
                } else {
                    i2 = 0;
                }
                textView3.setText(i2);
            }
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1247304nc.itemView, R.id.ns__res_0x7f0a5c82);
        Iterator it3 = ((ArrayList) c1247304nc.c.a).iterator();
        int i3 = 0;
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            User user4 = (User) it3.next();
            String uid2 = user3.getUid();
            if (user4 != null) {
                uid = user4.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid2, uid)) {
                if (i3 != -1) {
                    z = true;
                }
            } else {
                i3++;
            }
        }
        imageView2.setSelected(z);
        View view = c1247304nc.itemView;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ns__res_0x7f0a5c82).isSelected()) {
            StringBuilder sb2 = StringBuilderCache.get();
            String nickname = user3.getNickname();
            if (nickname != null) {
                str = nickname;
            }
            sb2.append(str);
            sb2.append(" 已选中");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            String nickname2 = user3.getNickname();
            if (nickname2 != null) {
                str = nickname2;
            }
            sb3.append(str);
            sb3.append(" 未选中");
            strRelease = StringBuilderCache.release(sb3);
        }
        view.setContentDescription(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExcludeAdapter(Fragment mFragment, String mEnterFrom, Function3<? super Integer, ? super User, ? super Boolean, Unit> function3, Function3<? super Integer, ? super Integer, ? super Boolean, Unit> function32) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.o = mFragment;
        this.p = mEnterFrom;
        this.q = function3;
        this.r = function32;
    }
}
