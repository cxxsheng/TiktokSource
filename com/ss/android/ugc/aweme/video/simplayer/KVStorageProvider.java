package com.ss.android.ugc.aweme.video.simplayer;

import X.InterfaceC470030IOo;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class KVStorageProvider implements IKVStorageProvider {
    public Map<String, Map<String, InterfaceC470030IOo>> providers = new ConcurrentHashMap();

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider
    public InterfaceC470030IOo getKVStorage(String str, final String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            Map<String, InterfaceC470030IOo> concurrentHashMap = this.providers.get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
                this.providers.put(str, concurrentHashMap);
            }
            InterfaceC470030IOo interfaceC470030IOo = concurrentHashMap.get(str2);
            if (interfaceC470030IOo == null) {
                if ("keva".equals(str)) {
                    interfaceC470030IOo = new InterfaceC470030IOo(str2) { // from class: X.0IVQ
                        public final Keva LIZIZ;

                        @Override // X.InterfaceC470030IOo
                        public final boolean clear() {
                            this.LIZIZ.clear();
                            return true;
                        }

                        @Override // X.InterfaceC470030IOo
                        public final long LIZIZ() {
                            if (TextUtils.isEmpty("last_adjust_bright_time")) {
                                return -1L;
                            }
                            return this.LIZIZ.getLong("last_adjust_bright_time", -1L);
                        }

                        {
                            this.LIZIZ = Keva.getRepo(str2);
                        }

                        @Override // X.InterfaceC470030IOo
                        public final String getString(String str3) {
                            if (TextUtils.isEmpty(str3)) {
                                return "";
                            }
                            return this.LIZIZ.getString(str3, "");
                        }

                        @Override // X.InterfaceC470030IOo
                        public final void removeString(String str3) {
                            if (TextUtils.isEmpty(str3)) {
                                return;
                            }
                            this.LIZIZ.erase(str3);
                        }

                        @Override // X.InterfaceC470030IOo
                        public final boolean LIZJ(long j) {
                            if (TextUtils.isEmpty("last_adjust_bright_time")) {
                                return false;
                            }
                            this.LIZIZ.storeLong("last_adjust_bright_time", j);
                            return true;
                        }

                        @Override // X.InterfaceC470030IOo
                        public final boolean putString(String str3, String str4) {
                            if (TextUtils.isEmpty(str3)) {
                                return false;
                            }
                            this.LIZIZ.storeString(str3, str4);
                            return true;
                        }
                    };
                } else {
                    interfaceC470030IOo = new InterfaceC470030IOo(str2) { // from class: X.0IVQ
                        public final Keva LIZIZ;

                        @Override // X.InterfaceC470030IOo
                        public final boolean clear() {
                            this.LIZIZ.clear();
                            return true;
                        }

                        @Override // X.InterfaceC470030IOo
                        public final long LIZIZ() {
                            if (TextUtils.isEmpty("last_adjust_bright_time")) {
                                return -1L;
                            }
                            return this.LIZIZ.getLong("last_adjust_bright_time", -1L);
                        }

                        {
                            this.LIZIZ = Keva.getRepo(str2);
                        }

                        @Override // X.InterfaceC470030IOo
                        public final String getString(String str3) {
                            if (TextUtils.isEmpty(str3)) {
                                return "";
                            }
                            return this.LIZIZ.getString(str3, "");
                        }

                        @Override // X.InterfaceC470030IOo
                        public final void removeString(String str3) {
                            if (TextUtils.isEmpty(str3)) {
                                return;
                            }
                            this.LIZIZ.erase(str3);
                        }

                        @Override // X.InterfaceC470030IOo
                        public final boolean LIZJ(long j) {
                            if (TextUtils.isEmpty("last_adjust_bright_time")) {
                                return false;
                            }
                            this.LIZIZ.storeLong("last_adjust_bright_time", j);
                            return true;
                        }

                        @Override // X.InterfaceC470030IOo
                        public final boolean putString(String str3, String str4) {
                            if (TextUtils.isEmpty(str3)) {
                                return false;
                            }
                            this.LIZIZ.storeString(str3, str4);
                            return true;
                        }
                    };
                }
                concurrentHashMap.put(str, interfaceC470030IOo);
            }
            return interfaceC470030IOo;
        }
        return InterfaceC470030IOo.LIZ;
    }
}
