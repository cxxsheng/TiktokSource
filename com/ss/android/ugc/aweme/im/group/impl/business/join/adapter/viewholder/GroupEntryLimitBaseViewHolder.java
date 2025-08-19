package com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder;

import X.C0FF8;
import X.C1836790xn0;
import X.C1837280xnn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS29S1100000_2;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.ActionExt;
import com.ss.android.ugc.aweme.im.service.model.EntryDetailTemplate;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryLimitExt;
import com.ss.android.ugc.aweme.im.service.model.Extra;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public abstract class GroupEntryLimitBaseViewHolder extends RecyclerView.ViewHolder {
    public final String a;
    public final int b;
    public final int c;
    public final ImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public String g;
    public EntryInfo h;
    public String i;
    public String j;

    public void m2() {
    }

    public void o2(boolean z) {
        if (z) {
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_ic_group_entry_limit_info_checked);
            }
            DuxTextView duxTextView = this.e;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f48));
                return;
            }
            return;
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.im_ic_group_entry_limit_info_unchecked);
        }
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 == null) {
            return;
        }
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f062438));
    }

    public void j2(Integer num) {
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f48));
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            duxTextView2.setEnabled(false);
        }
        if (num != null && num.intValue() == 4) {
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f113f2f));
            }
        } else {
            DuxTextView duxTextView4 = this.f;
            if (duxTextView4 != null) {
                duxTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f113f45));
            }
        }
        if (Intrinsics.areEqual(this.g, ProfileManager.VERSION)) {
            o2(true);
        }
    }

    public void l2(EntryLimitExt limit) {
        EntryDetailTemplate entryDetailTemplate;
        String followType;
        boolean z;
        String name;
        Extra extra;
        Intrinsics.checkNotNullParameter(limit, "limit");
        List<EntryDetailTemplate> entryDetailTemplate2 = limit.getEntryDetailTemplate();
        Integer key = null;
        if (entryDetailTemplate2 != null) {
            entryDetailTemplate = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate2);
        } else {
            entryDetailTemplate = null;
        }
        String entryDetail = limit.getEntryDetail();
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        if (entryDetailTemplate != null && (extra = entryDetailTemplate.getExtra()) != null) {
            followType = extra.getFollowType();
        } else {
            followType = null;
        }
        if (Intrinsics.areEqual(followType, "0")) {
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView2);
            }
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060976));
            }
            DuxTextView duxTextView4 = this.f;
            if (duxTextView4 != null) {
                duxTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f113f7f));
            }
            z = true;
        } else {
            z = false;
        }
        DuxTextView duxTextView5 = this.e;
        if (duxTextView5 != null) {
            if (entryDetailTemplate != null) {
                name = entryDetailTemplate.getName();
                key = entryDetailTemplate.getKey();
            } else {
                name = null;
            }
            duxTextView5.setText(k2(entryDetail, key, name, z));
        }
        DuxTextView duxTextView6 = this.f;
        if (duxTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS26S0200000_13(this, entryDetailTemplate, 47));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1837280xnn event) {
        EntryLimitExt entryLimitExt;
        List<EntryDetailTemplate> entryDetailTemplate;
        EntryDetailTemplate entryDetailTemplate2;
        Extra extra;
        Integer subscribeLevel;
        EntryLimitExt entryLimitExt2;
        Integer entryType;
        DuxTextView duxTextView;
        String followType;
        EntryLimitExt entryLimitExt3;
        List<EntryDetailTemplate> entryDetailTemplate3;
        EntryDetailTemplate entryDetailTemplate4;
        Extra extra2;
        Intrinsics.checkNotNullParameter(event, "event");
        EntryInfo entryInfo = this.h;
        if (entryInfo != null && (entryLimitExt2 = entryInfo.getEntryLimitExt()) != null && (entryType = entryLimitExt2.getEntryType()) != null && entryType.intValue() == 1 && (duxTextView = this.f) != null && duxTextView.getVisibility() == 0) {
            EntryInfo entryInfo2 = this.h;
            if (entryInfo2 != null && (entryLimitExt3 = entryInfo2.getEntryLimitExt()) != null && (entryDetailTemplate3 = entryLimitExt3.getEntryDetailTemplate()) != null && (entryDetailTemplate4 = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate3)) != null && (extra2 = entryDetailTemplate4.getExtra()) != null) {
                followType = extra2.getFollowType();
            } else {
                followType = null;
            }
            if (Intrinsics.areEqual(followType, "0")) {
                C0FF8 c0ff8 = new C0FF8();
                String str = this.j;
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = str;
                userRequestParam.LIZIZ = this.i;
                c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS897S0100000_13(this, 464));
            }
        }
        EntryInfo entryInfo3 = this.h;
        if (entryInfo3 != null && (entryLimitExt = entryInfo3.getEntryLimitExt()) != null && (entryDetailTemplate = entryLimitExt.getEntryDetailTemplate()) != null && (entryDetailTemplate2 = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate)) != null && (extra = entryDetailTemplate2.getExtra()) != null && (subscribeLevel = extra.getSubscribeLevel()) != null && subscribeLevel.intValue() == 1) {
            o2(true);
            m2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(java.lang.String r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder.i2(java.lang.String, boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupEntryLimitBaseViewHolder(View itemView, String sourceType, int i, int i2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.a = sourceType;
        this.b = i;
        this.c = i2;
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k9x);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k9s);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k9v);
    }

    public static String k2(String str, Integer num, String str2, boolean z) {
        String strReplace$default;
        String strRelease;
        String strSubstring;
        String strSubstring2 = null;
        if (str2 == null) {
            return null;
        }
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{{");
            sb.append(num);
            sb.append("}}");
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, StringBuilderCache.release(sb), str2, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        if (str2.length() > 7) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (strReplace$default != null) {
                strSubstring = strReplace$default.substring(0, 11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            sb2.append(strSubstring);
            sb2.append("...");
            if (strReplace$default != null) {
                strSubstring2 = strReplace$default.substring(str2.length() + 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            sb2.append(strSubstring2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = strReplace$default;
        }
        if (strRelease != null && strRelease.length() != 0 && z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" · ");
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public void h2(EntryInfo entryInfo, String str, String str2, Boolean bool) {
        boolean z;
        String jumpSchema;
        Integer entryType;
        boolean z2;
        String entryDetail;
        String jumpSchema2;
        DuxTextView duxTextView;
        String entryDetail2;
        EntryLimitExt entryLimitExt;
        EntryLimitExt entryLimitExt2;
        boolean z3;
        boolean z4;
        List<EntryDetailTemplate> entryDetailTemplate;
        EntryDetailTemplate entryDetailTemplate2;
        Extra extra;
        String secShopId;
        EntryDetailTemplate entryDetailTemplate3;
        Extra extra2;
        Integer joinStatus;
        String actionTitle;
        Integer actionType;
        String actionTitle2;
        DuxTextView duxTextView2;
        this.h = entryInfo;
        this.i = str2;
        this.j = str;
        if (entryInfo != null) {
            Integer status = entryInfo.getStatus();
            if (status != null && status.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            o2(z);
            Integer status2 = entryInfo.getStatus();
            if ((status2 == null || status2.intValue() != 1) && (jumpSchema = entryInfo.getJumpSchema()) != null && jumpSchema.length() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS29S1100000_2(this, jumpSchema, 27));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, null);
            }
            if (entryInfo.getTaskName() != null && (duxTextView2 = this.e) != null) {
                duxTextView2.setText(entryInfo.getTaskName());
            }
            ActionExt actionExt = entryInfo.getActionExt();
            if (actionExt != null && (actionTitle = actionExt.getActionTitle()) != null && StringUtilKt.isNotNullOrEmpty(actionTitle)) {
                DuxTextView duxTextView3 = this.f;
                if (duxTextView3 != null) {
                    ActionExt actionExt2 = entryInfo.getActionExt();
                    if (actionExt2 != null) {
                        actionTitle2 = actionExt2.getActionTitle();
                    } else {
                        actionTitle2 = null;
                    }
                    duxTextView3.setText(actionTitle2);
                }
                DuxTextView duxTextView4 = this.f;
                if (duxTextView4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView4);
                }
                ActionExt actionExt3 = entryInfo.getActionExt();
                if (actionExt3 != null && (actionType = actionExt3.getActionType()) != null && actionType.intValue() == 1) {
                    DuxTextView duxTextView5 = this.f;
                    if (duxTextView5 != null) {
                        duxTextView5.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060976));
                    }
                    DuxTextView duxTextView6 = this.f;
                    if (duxTextView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS16S0200000_2(this, entryInfo, 681));
                    }
                }
            } else {
                DuxTextView duxTextView7 = this.f;
                if (duxTextView7 != null) {
                    ViewExtensionsKt.makeGone(duxTextView7);
                }
            }
            EntryLimitExt entryLimitExt3 = entryInfo.getEntryLimitExt();
            if (entryLimitExt3 != null && (entryType = entryLimitExt3.getEntryType()) != null) {
                if (entryType.intValue() == 1) {
                    l2(entryLimitExt3);
                    return;
                }
                if (entryType.intValue() == 4) {
                    List<EntryDetailTemplate> entryDetailTemplate4 = entryLimitExt3.getEntryDetailTemplate();
                    if (entryDetailTemplate4 != null && (entryDetailTemplate3 = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate4)) != null && (extra2 = entryDetailTemplate3.getExtra()) != null && (joinStatus = extra2.getJoinStatus()) != null && joinStatus.intValue() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Integer status3 = entryInfo.getStatus();
                    if (status3 != null && status3.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i2("bind", z3, z4);
                    Integer status4 = entryInfo.getStatus();
                    if ((status4 != null && status4.intValue() == 1) || (entryDetailTemplate = entryLimitExt3.getEntryDetailTemplate()) == null || (entryDetailTemplate2 = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate)) == null || (extra = entryDetailTemplate2.getExtra()) == null || (secShopId = extra.getSecShopId()) == null || secShopId.length() == 0) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(Single.fromObservable(C1836790xn0.LIZ.fetchEcomMemberJoinStatus(secShopId)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 184), 21), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(408), 21)), "subscribe(...)");
                    return;
                }
                if (entryType.intValue() != 11) {
                    return;
                }
                Integer status5 = entryInfo.getStatus();
                if (status5 != null && status5.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String entryBtn = entryLimitExt3.getEntryBtn();
                EntryInfo entryInfo2 = this.h;
                if (entryInfo2 != null && (entryLimitExt2 = entryInfo2.getEntryLimitExt()) != null) {
                    entryDetail = entryLimitExt2.getEntryDetail();
                } else {
                    entryDetail = null;
                }
                if (!TextUtils.isEmpty(entryDetail) && (duxTextView = this.e) != null) {
                    EntryInfo entryInfo3 = this.h;
                    if (entryInfo3 != null && (entryLimitExt = entryInfo3.getEntryLimitExt()) != null) {
                        entryDetail2 = entryLimitExt.getEntryDetail();
                    } else {
                        entryDetail2 = null;
                    }
                    duxTextView.setText(entryDetail2);
                }
                o2(z2);
                if (z2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, null);
                    DuxTextView duxTextView8 = this.e;
                    if (duxTextView8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView8, null);
                    }
                    DuxTextView duxTextView9 = this.f;
                    if (duxTextView9 == null) {
                        return;
                    }
                    duxTextView9.setVisibility(8);
                    return;
                }
                EntryInfo entryInfo4 = this.h;
                if (entryInfo4 != null && (jumpSchema2 = entryInfo4.getJumpSchema()) != null && jumpSchema2.length() > 0) {
                    DuxTextView duxTextView10 = this.f;
                    if (duxTextView10 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView10, new ACListenerS29S1100000_2(this, jumpSchema2, 28));
                    }
                } else {
                    DuxTextView duxTextView11 = this.f;
                    if (duxTextView11 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView11, null);
                    }
                }
                DuxTextView duxTextView12 = this.f;
                if (duxTextView12 != null) {
                    duxTextView12.setText(entryBtn);
                }
                DuxTextView duxTextView13 = this.f;
                if (duxTextView13 != null) {
                    duxTextView13.setVisibility(0);
                }
                DuxTextView duxTextView14 = this.f;
                if (duxTextView14 == null) {
                    return;
                }
                duxTextView14.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060976));
            }
        }
    }
}
