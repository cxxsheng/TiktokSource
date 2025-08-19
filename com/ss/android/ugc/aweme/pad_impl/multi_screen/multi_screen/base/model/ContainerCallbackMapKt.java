package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model;

import X.AbstractC21648819hD;
import X.C21648619hB;
import X.C21649119hG;
import X.InterfaceC2265901Dfl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner.CompilationInnerContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.music_page.split_config.MusicPageContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config.UserProfileContainerCallback;
import java.util.HashMap;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ContainerCallbackMapKt {
    public static final HashMap<String, Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>> LIZ;

    static {
        HashMap<String, Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>> map = new HashMap<>();
        map.put("profile_split_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$1) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new UserProfileContainerCallback(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("profile_split_container_comment", (ContainerCallbackMapKt$ContainerCallbackMap$1$2) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$2
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21648619hB(fragmentActivity2, containerFragment, fragment, splitScreenType) { // from class: X.19hF
                    public final InterfaceC2265901Dfl LJIIIIZZ;

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean h0() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragmentActivity2, containerFragment, fragment, splitScreenType);
                        Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                        this.LJIIIIZZ = containerFragment;
                    }
                };
            }
        });
        map.put("profile_split_container_desc", (ContainerCallbackMapKt$ContainerCallbackMap$1$3) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21648619hB(fragmentActivity2, containerFragment, fragment, splitScreenType) { // from class: X.19hJ
                    public final InterfaceC2265901Dfl LJIIIIZZ;

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean a0() {
                        return true;
                    }

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean h0() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragmentActivity2, containerFragment, fragment, splitScreenType);
                        Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                        this.LJIIIIZZ = containerFragment;
                    }
                };
            }
        });
        map.put("music_page_split_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$4) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new MusicPageContainerCallback(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("compilation_inner_split_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$5) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$5
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new CompilationInnerContainerCallback(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("compilation_comment_split_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$6) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$6
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new CommentContainerCallback(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("shop_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$7) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$7
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21649119hG(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("shop_member", (ContainerCallbackMapKt$ContainerCallbackMap$1$8) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$8
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21649119hG(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("shop_store_container", (ContainerCallbackMapKt$ContainerCallbackMap$1$9) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$9
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21648619hB(fragmentActivity2, containerFragment, fragment, splitScreenType) { // from class: X.19eP
                    public final FragmentActivity LJIIIIZZ;
                    public final InterfaceC2265901Dfl LJIIIZ;
                    public Fragment LJIIJ;
                    public final String LJIIJJI;

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean h0() {
                        return true;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD
                    public final FragmentActivity LIZIZ() {
                        return this.LJIIIIZZ;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final Fragment getFragment() {
                        return this.LJIIJ;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final String p0() {
                        return this.LJIIJJI;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final void setFragment(Fragment fragment2) {
                        this.LJIIJ = fragment2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragmentActivity2, containerFragment, fragment, splitScreenType);
                        Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                        this.LJIIIIZZ = fragmentActivity2;
                        this.LJIIIZ = containerFragment;
                        this.LJIIJ = fragment;
                        this.LJIIJJI = splitScreenType;
                    }
                };
            }
        });
        map.put("debug", (ContainerCallbackMapKt$ContainerCallbackMap$1$10) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$10
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21648619hB(fragmentActivity2, containerFragment, fragment, splitScreenType);
            }
        });
        map.put("gamecp_detail_page", (ContainerCallbackMapKt$ContainerCallbackMap$1$11) new Function4<FragmentActivity, InterfaceC2265901Dfl, Fragment, String, AbstractC21648819hD>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.model.ContainerCallbackMapKt$ContainerCallbackMap$1$11
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ AbstractC21648819hD invoke(FragmentActivity fragmentActivity, InterfaceC2265901Dfl interfaceC2265901Dfl, Fragment fragment, String str) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2265901Dfl containerFragment = interfaceC2265901Dfl;
                String splitScreenType = str;
                Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                return new C21648619hB(fragmentActivity2, containerFragment, fragment, splitScreenType) { // from class: X.19eQ
                    public final FragmentActivity LJIIIIZZ;
                    public final InterfaceC2265901Dfl LJIIIZ;
                    public Fragment LJIIJ;
                    public final String LJIIJJI;

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean h0() {
                        return true;
                    }

                    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final boolean j0() {
                        return false;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD
                    public final FragmentActivity LIZIZ() {
                        return this.LJIIIIZZ;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final Fragment getFragment() {
                        return this.LJIIJ;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final String p0() {
                        return this.LJIIJJI;
                    }

                    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
                    public final void setFragment(Fragment fragment2) {
                        this.LJIIJ = fragment2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragmentActivity2, containerFragment, fragment, splitScreenType);
                        Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
                        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
                        this.LJIIIIZZ = fragmentActivity2;
                        this.LJIIIZ = containerFragment;
                        this.LJIIJ = fragment;
                        this.LJIIJJI = splitScreenType;
                    }
                };
            }
        });
        LIZ = map;
    }
}
