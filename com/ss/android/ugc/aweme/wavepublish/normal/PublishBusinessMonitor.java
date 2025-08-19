package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.AbstractC745520T6d;
import X.C0T40;
import X.C0T41;
import X.C0T42;
import X.C0T5N;
import X.C0T5O;
import X.C0T5T;
import X.C0T6T;
import X.C0T6V;
import X.C0T6X;
import X.C0T6Z;
import X.C0T7E;
import X.C0TEP;
import X.C0TGL;
import X.C0TGN;
import X.C0TZU;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C744950T3y;
import X.C745140T4r;
import X.C745150T4s;
import X.C747260TCv;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.InfiniCloudCompileManager;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MixedMaterialsPublishTimer;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS46S0210000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishBusinessMonitor extends C0T6T {
    public C0T41 LJ;
    public C744950T3y LJFF;
    public InterfaceC744940T3x LJI;
    public C0T5N LJII;
    public C745140T4r LJIIIIZZ;
    public PublishModel LJIIIZ;
    public CloudCompileManager LJIIJ;
    public InfiniCloudCompileManager LJIIJJI;
    public C0T5O LJIIL;
    public C0T5O LJIILIIL;
    public C0T5O LJIILJJIL;
    public C0T5O LJIILL;
    public C0T5O LJIILLIIL;
    public MixedMaterialsPublishTimer LJIIZILJ;
    public C0T40 LJIJ;
    public C747260TCv LJIJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(777:0|2|(1:4)(1:247)|5|(1:7)(1:246)|8|(1:10)(3:242|(1:244)|245)|11|(1:13)(1:241)|14|(2:237|(1:239)(1:240))(2:18|(2:234|(1:236)(0))(2:24|(1:26)(0)))|27|(1:29)(1:233)|30|(1:32)(1:232)|33|(1:231)(1:37)|38|(3:40|(1:42)|43)(3:227|(1:229)|230)|44|(1:46)|47|(1:49)(5:220|(1:222)|223|(1:225)|226)|50|(2:52|(751:54|55|(1:57)|58|(1:60)(1:213)|(2:62|(1:64)(1:208))(3:209|(1:211)|212)|65|(1:67)|68|(1:70)|71|(1:73)|74|(1:76)|77|(1:79)(1:207)|80|(1:82)|83|(1:85)|86|(1:88)|89|(1:91)|92|(1:94)(1:206)|95|(1:97)|98|(1:100)(1:205)|101|(1:103)|104|(1:106)(1:204)|107|(1:109)|110|(1:112)|113|(1:115)|116|(1:118)|119|(1:121)|122|(1:124)|125|(1:127)|128|(1:130)|131|(1:133)(1:203)|134|(1:136)|137|(1:139)|140|(1:142)|143|(1:145)|146|(1:148)|149|(1:151)|152|(1:154)|155|(1:157)|158|(1:160)|161|(1:163)|164|(1:166)|167|(1:169)(1:202)|170|(1:172)|173|(1:175)|176|(1:178)|179|(1:181)|182|(1:184)|185|(1:187)(1:201)|188|(1:190)|191|(1:193)|194|(1:196)|197|(2:200|198)|2131|248|(1:250)|251|(1:(3:258|259|(2:261|(8:486|272|(1:485)(1:278)|279|(1:484)(1:283)|284|(1:483)(1:288)|289)(6:263|(1:265)|266|(3:268|(1:270)|271)(0)|272|(4:274|485|279|(4:281|484|284|(3:286|483|289)(0))(0))(0)))(0))(4:256|(0)|259|(0)(0)))|290|(1:292)|293|(1:295)(1:482)|296|(1:298)|299|(1:301)|302|(1:304)|305|(1:307)|308|(1:310)|311|(1:313)|314|(1:316)|317|(1:319)|320|(1:322)|323|(1:325)|326|(1:328)|329|(1:331)|332|(1:334)|335|(1:337)|338|(1:340)|341|(1:343)|344|(1:346)|347|(1:349)|350|(1:352)|353|(1:355)|356|(1:358)|359|(1:361)|362|(6:364|(1:368)|369|(1:371)(1:481)|372|(2:480|380)(5:374|(1:376)(1:479)|377|(1:379)(0)|380))|381|(1:383)|384|(1:388)|389|(3:391|(1:393)|394)|395|(1:397)|398|(3:400|(1:402)|403)|404|(1:406)|407|(1:413)|414|(1:416)|417|(1:419)|(5:421|(1:423)(1:478)|424|(1:426)(1:477)|427)|428|(1:430)|431|(1:433)|434|(1:436)|437|(1:439)|440|(1:442)|(1:476)(1:446)|447|(1:449)(2:472|(1:474)(1:475))|450|(4:452|(1:454)|455|(38:457|(1:459)|460|(1:471)(1:466)|467|(2:470|468)|2132|487|(2:490|488)|2133|491|(2:494|492)|2134|495|(2:498|496)|2135|499|(2:502|500)|2136|503|(2:506|504)|2137|507|(2:510|508)|2138|511|(2:514|512)|2139|515|(2:518|516)|2140|519|(2:522|520)|2141|523|(2:526|524)|2142|577))(8:527|(1:529)|530|(1:532)(1:574)|533|(1:535)|536|(4:538|(1:540)|541|(6:543|(1:545)|546|(8:549|(6:551|(1:553)|554|(1:556)|557|(1:573)(1:565))|566|(1:568)|569|(3:2189|571|2192)(3:2188|572|2191)|2190|547)|2187|575))(1:576))|578|(1:580)|581|(1:583)|584|(1:586)|587|(3:589|(1:591)|592)|593|(1:595)|596|(4:598|(1:600)|601|(3:603|(1:605)|606))|607|(1:609)|610|(5:612|(1:614)|615|(1:617)|618)|619|(1:621)|622|(1:880)(1:628)|629|(1:631)|632|(1:634)(1:879)|635|(1:637)|638|(1:640)|641|(1:643)|644|(1:646)|647|(1:878)(4:649|(1:651)|652|(1:654)(0))|655|(1:657)|658|(4:660|(1:662)|663|(3:667|(1:669)|670))|671|(1:673)|674|(1:676)|677|(1:679)|680|(1:682)|683|(3:685|(1:687)|688)|689|(1:691)|692|(4:694|(1:696)|697|(3:699|(1:701)|702))|703|(1:705)|706|(3:708|(1:710)|711)|712|(1:714)|715|(1:719)|720|(1:722)|723|(1:725)|726|(1:728)(1:877)|729|(1:731)|732|(1:734)|735|(1:737)|738|(1:740)|741|(1:743)|744|(1:746)|747|(1:749)|750|(1:752)|753|(15:755|(1:757)|758|(1:760)|761|(1:763)|764|(1:766)(1:876)|767|(1:769)|770|(1:772)(1:875)|773|(1:775)|776)|777|(1:779)|780|(1:782)(4:869|(1:871)|872|(1:874))|783|(1:785)|786|(4:853|(1:855)|856|(2:(4:862|(1:864)|865|(1:792))|868)(0))(0)|793|(1:795)|796|(1:798)|799|(1:801)(1:852)|802|(1:804)|805|(1:809)|810|(1:812)|813|(1:815)|816|(3:820|(1:822)|823)|824|(1:826)|827|(1:829)(1:851)|830|(1:832)|833|(1:837)|838|(1:840)|841|(3:843|(4:846|(1:2148)(3:2145|850|2149)|2146|844)|2143)|881|(1:883)|884|(1:886)|887|(1:889)|890|(1:892)|893|(1:895)|896|(1:898)|899|(1:901)|902|(1:904)(1:966)|905|(1:907)|908|(3:962|(1:964)|965)(4:914|(1:916)|917|(0)(10:923|(1:925)|926|(1:928)(1:961)|929|(1:931)|932|(1:934)(1:960)|935|(1:937)(1:959)))|938|(3:940|(1:942)|943)(3:955|(1:957)|958)|944|(1:946)|947|(3:951|(2:954|952)|2150)|967|(1:969)|970|(2:973|971)|2151|974|(4:976|(1:978)|979|(4:981|(1:983)|984|(3:986|(1:988)|989)))|990|(1:992)|993|(1:995)|996|(1:998)|999|(1:1001)|1002|(5:1004|(1:1006)|1007|(1:1009)(1:1178)|1010)(1:1179)|1011|(1:1013)|1014|(1:1177)(1:1020)|1021|(5:1023|(1:1025)|1026|(1:1028)(1:1175)|1029)(1:1176)|1030|(1:1032)|1033|(4:1035|(1:1037)|1038|(1:1174)(1:1042))|1043|(1:1045)|1046|(1:1048)|1049|(1:1055)(1:1173)|1056|(1:1058)|1059|(1:1061)(1:1172)|1062|(1:1064)|1065|(1:1067)|1068|(1:1070)|1071|(1:1073)|1074|(1:1076)|1077|(1:1079)|1080|(1:1082)|1083|(1:1085)|1086|(1:1088)|1089|(1:1093)|1094|(1:1096)|1097|(1:1101)|1102|(1:1104)|1105|(1:1107)(4:1166|(1:1168)|1169|(1:1171))|1108|(1:1110)|1111|(1:1117)|1118|(1:1120)|1121|(4:1123|(1:1125)|1126|(3:1130|(1:1132)|1133))|1134|(1:1136)|1137|(3:1139|(1:1141)|1142)|1143|(1:1145)|1146|(1:1148)|1149|(1:1151)|1152|(1:1156)|1157|(1:1159)|1160|(3:1162|(2:1165|1163)|2152)|1180|(1:1182)|1183|(1:1185)|1186|(9:1188|(1:1190)|1191|(1:1193)|1194|(1:1196)|1197|(1:1199)(2:1275|(1:1277)(2:1278|(1:1280)(2:2123|2124)))|1200)|1201|(1:1203)|1204|(1:1206)(1:1274)|1207|(1:1209)|1210|(1:1212)|1213|(1:1215)|1216|(1:1222)(3:1266|(4:1269|(1:2158)(3:2155|1273|2159)|2156|1267)|2153)|1223|(1:1225)|1226|(1:1229)|1230|(1:1232)|1233|(1:1265)(1:1241)|1242|(1:1245)|1246|(1:1248)|1249|(3:1259|(4:1262|(3:2161|1264|2164)(1:2163)|2162|1260)|2160)|1281|(1:1283)|1284|(1:1286)(1:1416)|1287|(1:1289)|1290|(1:1292)|1293|(3:1295|(1:1297)|1298)|1299|(1:1301)|1302|(1:1304)(1:1415)|1305|(1:1307)|1308|(1:1310)|1311|(1:1313)|1314|(4:1316|(1:1414)(1:1322)|1323|(1:1325))|1326|(1:1328)|1329|(11:1331|(1:1333)|1334|(1:1336)|1337|(1:1339)|1340|(1:1342)(1:1413)|1343|(1:1345)|1346)|1347|(1:1349)|1350|(1:1412)(1:1356)|1357|(18:1359|(1:1361)|1362|(1:1410)(15:1366|(1:1368)|1369|(1:1371)(1:1409)|1372|(1:1374)(1:1408)|1375|(1:1377)(1:1407)|1378|(1:1380)(1:1406)|1381|(1:1383)(1:1405)|1384|(1:1386)|1387)|1411|1369|(0)(0)|1372|(0)(0)|1375|(0)(0)|1378|(0)(0)|1381|(0)(0)|1384|(0)|1387)|1388|(1:1390)|1391|(3:1401|(2:1404|1402)|2165)|1417|(1:1419)|1420|(2:1423|1421)|2166|1424|(1:1426)|1427|(3:1429|(3:1431|(4:1434|(3:2168|1436|2171)(1:2170)|2169|1432)|2167)|1437)|1438|(1:1440)|1441|(3:1445|(2:1448|1446)|2172)|1449|(1:1451)|1452|(13:1454|(1:1456)|1457|(1:1459)|1460|(1:1462)|1463|(1:1465)(1:1489)|1466|(1:1468)|1469|(1:1471)(1:1488)|1472)|1473|(1:1475)|1476|(3:1484|(2:1487|1485)|2173)|1490|(1:1492)|1493|(2:1496|1494)|2174|1497|(1:1499)|1500|(2:1503|1501)|2175|1504|(1:1506)|1507|(1:1509)|1510|(227:1512|(0)(1:1516)|1517|(7:2125|1522|(1:1524)|1525|1528|(1:1530)|1531)|1532|(1:1534)|1535|(1:1537)|1538|(1:1540)|1541|(1:1543)(1:1932)|1544|(5:1546|(1:1548)|1549|(1:1551)(1:1931)|1552)|1553|(1:1555)|1556|(1:1558)(1:1930)|1559|(5:1561|(1:1563)|1564|(1:1566)(1:1929)|1567)|1568|(1:1570)|1571|(1:1573)(1:1928)|1574|(5:1576|(1:1578)|1579|(1:1581)(1:1927)|1582)|1583|(1:1585)|1586|(1:1588)|1589|(4:1595|(1:1597)|1598|(1:1600)(1:1926))|1601|(1:1603)|1604|(4:1610|(1:1612)|1613|(1:1615)(1:1925))|1616|(1:1618)|1619|(4:1916|(1:1918)|1919|(1:1924)(1:1923))(1:1623)|1624|(1:1626)|1627|(2:1629|(1:1631))|1632|(1:1634)|1635|(1:1637)|1638|(4:1642|(1:1644)|1645|(4:1647|(1:1649)|1650|(4:1654|(1:1656)|1657|(1:1659))(0))(1:1915))(0)|1660|(1:1662)|1663|(1:1665)|1666|(1:1668)|1669|(4:1673|(1:1675)|1676|(17:1678|(1:1680)|1681|(1:1683)|1684|(1:1686)|1687|(1:1691)|1692|(1:1694)|1695|(1:1699)|1700|(1:1702)|1703|(1:1707)|1708))|1709|(1:1711)|1712|(1:1714)|1715|(1:1717)|1718|(1:1722)|1723|(1:1725)|1726|(1:1728)|1729|(1:1731)|1732|(1:1734)|1735|(1:1737)(1:1914)|1738|(1:1740)|1741|(1:1743)|1744|(1:1746)|1747|(1:1749)|1750|(1:1752)|1753|(1:1755)|1756|(1:1758)|1759|(1:1761)|1762|(1:1764)|1765|(1:1767)|1768|(1:1770)|1771|(1:1773)|1774|(1:1913)(1:1784)|1785|(1:1912)(1:1795)|1796|(1:1798)(1:1911)|1799|(1:1910)(1:1811)|1812|(1:1909)(1:1818)|1819|(1:1908)(1:1822)|1823|(1:1825)|1826|(1:1828)(1:1907)|1829|(1:1831)|1832|(5:1836|(1:1838)|1839|(1:1843)|1844)|1845|(1:1847)|1848|(1:1850)|1851|(1:1857)|1858|(1:1860)|1861|(1:1863)|1864|(1:1866)(1:1906)|1867|(1:1869)|1870|(1:1872)|1873|(1:1875)|1876|(1:1905)(4:1878|(1:1880)|1881|(1:1883)(0))|1884|(1:1886)|1887|(1:1889)|1890|(1:1892)|1893|(1:1897)|1898|(1:1900)|1901|(1:1903)|1904|2127|1933|1936|(1:1938)|1939|(11:1941|(1:1943)|1944|(1:1946)|1947|(1:1949)(3:2028|(1:2030)|2031)|1950|(1:1952)|1953|(1:1955)(1:2027)|1956)|1957|(1:1959)|1960|(1:2026)(1:1964)|1965|(1:1967)|1968|(1:1970)|1971|(1:1975)|1976|(1:1978)|1979|(1:1981)|1982|(1:1984)|1985|(1:1989)|1990|(1:1992)|1993|(1:1997)|1998|(1:2000)|2001|(1:2003)|2004|(1:2006)|2007|(1:2009)|2010|(6:2018|(4:2021|(1:2181)(3:2178|2025|2182)|2179|2019)|2176|2032|(2:2035|2033)|2183)|2036|(1:2038)|2039|(2:2042|2040)|2184|2043|(1:2045)|2046|(3:2050|(2:2053|2051)|2185)|2054|(6:2056|(1:2058)|2059|(1:2061)(1:2080)|2062|(4:2071|(1:2073)|2074|(3:2076|(2:2079|2077)|2186))(4:2064|(1:2066)|2067|(0)))|2081|(1:2083)|2084|(1:2086)|2087|(1:2089)(4:2094|(1:2096)|2097|(1:2099))|2090|(1:2092)|2093|2129|2100|(1:2102)|2103|(1:2105)|2106|(1:2108)|2109|(1:2111)|2112|2115|(1:2117)|2118|(1:2120)|2121|2122)(1:1520)|1521|1517|(0)|1532|(0)|1535|(0)|1538|(0)|1541|(0)(0)|1544|(0)|1553|(0)|1556|(0)(0)|1559|(0)|1568|(0)|1571|(0)(0)|1574|(0)|1583|(0)|1586|(0)|1589|(5:1591|1595|(0)|1598|(0)(0))(0)|1601|(0)|1604|(5:1606|1610|(0)|1613|(0)(0))(0)|1616|(0)|1619|(5:1621|1916|(0)|1919|(2:1921|1924)(0))(0)|1624|(0)|1627|(0)|1632|(0)|1635|(0)|1638|(5:1640|1642|(0)|1645|(0)(0))(0)|1660|(0)|1663|(0)|1666|(0)|1669|(5:1671|1673|(0)|1676|(0))|1709|(0)|1712|(0)|1715|(0)|1718|(2:1720|1722)|1723|(0)|1726|(0)|1729|(0)|1732|(0)|1735|(0)(0)|1738|(0)|1741|(0)|1744|(0)|1747|(0)|1750|(0)|1753|(0)|1756|(0)|1759|(0)|1762|(0)|1765|(0)|1768|(0)|1771|(0)|1774|(2:1776|1913)(0)|1785|(2:1787|1912)(0)|1796|(0)(0)|1799|(2:1801|1910)(0)|1812|(2:1814|1909)(0)|1819|(1:1908)(0)|1823|(0)|1826|(0)(0)|1829|(0)|1832|(5:1834|1836|(0)|1839|(3:1841|1843|1844)(0))|1845|(0)|1848|(0)|1851|(3:1853|1855|1857)|1858|(0)|1861|(0)|1864|(0)(0)|1867|(0)|1870|(0)|1873|(0)|1876|(0)(0)|1884|(0)|1887|(0)|1890|(0)|1893|(2:1895|1897)|1898|(0)|1901|(0)|1904|2127|1933|1936|(0)|1939|(0)|1957|(0)|1960|(2:1962|2026)(0)|1965|(0)|1968|(0)|1971|(2:1973|1975)|1976|(0)|1979|(0)|1982|(0)|1985|(2:1987|1989)|1990|(0)|1993|(2:1995|1997)|1998|(0)|2001|(0)|2004|(0)|2007|(0)|2010|(9:2012|2014|2016|2018|(1:2019)|2176|2032|(1:2033)|2183)|2036|(0)|2039|(1:2040)|2184|2043|(0)|2046|(4:2048|2050|(1:2051)|2185)|2054|(0)|2081|(0)|2084|(0)|2087|(0)(0)|2090|(0)|2093|2129|2100|(0)|2103|(0)|2106|(0)|2109|(0)|2112|2115|(0)|2118|(0)|2121|2122)(753:216|(1:218)|219|55|(0)|58|(0)(0)|(0)(0)|65|(0)|68|(0)|71|(0)|74|(0)|77|(0)(0)|80|(0)|83|(0)|86|(0)|89|(0)|92|(0)(0)|95|(0)|98|(0)(0)|101|(0)|104|(0)(0)|107|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|(0)|125|(0)|128|(0)|131|(0)(0)|134|(0)|137|(0)|140|(0)|143|(0)|146|(0)|149|(0)|152|(0)|155|(0)|158|(0)|161|(0)|164|(0)|167|(0)(0)|170|(0)|173|(0)|176|(0)|179|(0)|182|(0)|185|(0)(0)|188|(0)|191|(0)|194|(0)|197|(1:198)|2131|248|(0)|251|(0)|290|(0)|293|(0)(0)|296|(0)|299|(0)|302|(0)|305|(0)|308|(0)|311|(0)|314|(0)|317|(0)|320|(0)|323|(0)|326|(0)|329|(0)|332|(0)|335|(0)|338|(0)|341|(0)|344|(0)|347|(0)|350|(0)|353|(0)|356|(0)|359|(0)|362|(0)|381|(0)|384|(2:386|388)|389|(0)|395|(0)|398|(0)|404|(0)|407|(3:409|411|413)|414|(0)|417|(0)|(0)|428|(0)|431|(0)|434|(0)|437|(0)|440|(0)|(2:444|476)(0)|447|(0)(0)|450|(0)(0)|578|(0)|581|(0)|584|(0)|587|(0)|593|(0)|596|(0)|607|(0)|610|(0)|619|(0)|622|(2:624|880)(0)|629|(0)|632|(0)(0)|635|(0)|638|(0)|641|(0)|644|(0)|647|(0)(0)|655|(0)|658|(0)|671|(0)|674|(0)|677|(0)|680|(0)|683|(0)|689|(0)|692|(0)|703|(0)|706|(0)|712|(0)|715|(2:717|719)|720|(0)|723|(0)|726|(0)(0)|729|(0)|732|(0)|735|(0)|738|(0)|741|(0)|744|(0)|747|(0)|750|(0)|753|(0)|777|(0)|780|(0)(0)|783|(0)|786|(5:788|853|(0)|856|(3:858|(0)|868)(0))(0)|793|(0)|796|(0)|799|(0)(0)|802|(0)|805|(2:807|809)|810|(0)|813|(0)|816|(4:818|820|(0)|823)|824|(0)|827|(0)(0)|830|(0)|833|(2:835|837)|838|(0)|841|(0)|881|(0)|884|(0)|887|(0)|890|(0)|893|(0)|896|(0)|899|(0)|902|(0)(0)|905|(0)|908|(4:910|962|(0)|965)(0)|938|(0)(0)|944|(0)|947|(4:949|951|(1:952)|2150)|967|(0)|970|(1:971)|2151|974|(0)|990|(0)|993|(0)|996|(0)|999|(0)|1002|(0)(0)|1011|(0)|1014|(2:1016|1177)(0)|1021|(0)(0)|1030|(0)|1033|(0)|1043|(0)|1046|(0)|1049|(3:1051|1053|1055)(2:1053|1055)|1056|(0)|1059|(0)(0)|1062|(0)|1065|(0)|1068|(0)|1071|(0)|1074|(0)|1077|(0)|1080|(0)|1083|(0)|1086|(0)|1089|(2:1091|1093)|1094|(0)|1097|(2:1099|1101)|1102|(0)|1105|(0)(0)|1108|(0)|1111|(3:1113|1115|1117)|1118|(0)|1121|(0)|1134|(0)|1137|(0)|1143|(0)|1146|(0)|1149|(0)|1152|(2:1154|1156)|1157|(0)|1160|(0)|1180|(0)|1183|(0)|1186|(0)|1201|(0)|1204|(0)(0)|1207|(0)|1210|(0)|1213|(0)|1216|(3:1218|1220|1222)(0)|1223|(0)|1226|(1:1229)|1230|(0)|1233|(2:1235|1265)(0)|1242|(1:1245)(0)|1246|(0)|1249|(7:1251|1253|1255|1257|1259|(1:1260)|2160)|1281|(0)|1284|(0)(0)|1287|(0)|1290|(0)|1293|(0)|1299|(0)|1302|(0)(0)|1305|(0)|1308|(0)|1311|(0)|1314|(0)|1326|(0)|1329|(0)|1347|(0)|1350|(2:1352|1412)(0)|1357|(0)|1388|(0)|1391|(7:1393|1395|1397|1399|1401|(1:1402)|2165)|1417|(0)|1420|(1:1421)|2166|1424|(0)|1427|(0)|1438|(0)|1441|(4:1443|1445|(1:1446)|2172)|1449|(0)|1452|(0)|1473|(0)|1476|(6:1478|1480|1482|1484|(1:1485)|2173)|1490|(0)|1493|(1:1494)|2174|1497|(0)|1500|(1:1501)|2175|1504|(0)|1507|(0)|1510|(0)(0)|1521|1517|(0)|1532|(0)|1535|(0)|1538|(0)|1541|(0)(0)|1544|(0)|1553|(0)|1556|(0)(0)|1559|(0)|1568|(0)|1571|(0)(0)|1574|(0)|1583|(0)|1586|(0)|1589|(0)(0)|1601|(0)|1604|(0)(0)|1616|(0)|1619|(0)(0)|1624|(0)|1627|(0)|1632|(0)|1635|(0)|1638|(0)(0)|1660|(0)|1663|(0)|1666|(0)|1669|(0)|1709|(0)|1712|(0)|1715|(0)|1718|(0)|1723|(0)|1726|(0)|1729|(0)|1732|(0)|1735|(0)(0)|1738|(0)|1741|(0)|1744|(0)|1747|(0)|1750|(0)|1753|(0)|1756|(0)|1759|(0)|1762|(0)|1765|(0)|1768|(0)|1771|(0)|1774|(0)(0)|1785|(0)(0)|1796|(0)(0)|1799|(0)(0)|1812|(0)(0)|1819|(0)(0)|1823|(0)|1826|(0)(0)|1829|(0)|1832|(0)|1845|(0)|1848|(0)|1851|(0)|1858|(0)|1861|(0)|1864|(0)(0)|1867|(0)|1870|(0)|1873|(0)|1876|(0)(0)|1884|(0)|1887|(0)|1890|(0)|1893|(0)|1898|(0)|1901|(0)|1904|2127|1933|1936|(0)|1939|(0)|1957|(0)|1960|(0)(0)|1965|(0)|1968|(0)|1971|(0)|1976|(0)|1979|(0)|1982|(0)|1985|(0)|1990|(0)|1993|(0)|1998|(0)|2001|(0)|2004|(0)|2007|(0)|2010|(0)|2036|(0)|2039|(1:2040)|2184|2043|(0)|2046|(0)|2054|(0)|2081|(0)|2084|(0)|2087|(0)(0)|2090|(0)|2093|2129|2100|(0)|2103|(0)|2106|(0)|2109|(0)|2112|2115|(0)|2118|(0)|2121|2122))(1:214)|215|219|55|(0)|58|(0)(0)|(0)(0)|65|(0)|68|(0)|71|(0)|74|(0)|77|(0)(0)|80|(0)|83|(0)|86|(0)|89|(0)|92|(0)(0)|95|(0)|98|(0)(0)|101|(0)|104|(0)(0)|107|(0)|110|(0)|113|(0)|116|(0)|119|(0)|122|(0)|125|(0)|128|(0)|131|(0)(0)|134|(0)|137|(0)|140|(0)|143|(0)|146|(0)|149|(0)|152|(0)|155|(0)|158|(0)|161|(0)|164|(0)|167|(0)(0)|170|(0)|173|(0)|176|(0)|179|(0)|182|(0)|185|(0)(0)|188|(0)|191|(0)|194|(0)|197|(1:198)|2131|248|(0)|251|(0)|290|(0)|293|(0)(0)|296|(0)|299|(0)|302|(0)|305|(0)|308|(0)|311|(0)|314|(0)|317|(0)|320|(0)|323|(0)|326|(0)|329|(0)|332|(0)|335|(0)|338|(0)|341|(0)|344|(0)|347|(0)|350|(0)|353|(0)|356|(0)|359|(0)|362|(0)|381|(0)|384|(0)|389|(0)|395|(0)|398|(0)|404|(0)|407|(0)|414|(0)|417|(0)|(0)|428|(0)|431|(0)|434|(0)|437|(0)|440|(0)|(0)(0)|447|(0)(0)|450|(0)(0)|578|(0)|581|(0)|584|(0)|587|(0)|593|(0)|596|(0)|607|(0)|610|(0)|619|(0)|622|(0)(0)|629|(0)|632|(0)(0)|635|(0)|638|(0)|641|(0)|644|(0)|647|(0)(0)|655|(0)|658|(0)|671|(0)|674|(0)|677|(0)|680|(0)|683|(0)|689|(0)|692|(0)|703|(0)|706|(0)|712|(0)|715|(0)|720|(0)|723|(0)|726|(0)(0)|729|(0)|732|(0)|735|(0)|738|(0)|741|(0)|744|(0)|747|(0)|750|(0)|753|(0)|777|(0)|780|(0)(0)|783|(0)|786|(0)(0)|793|(0)|796|(0)|799|(0)(0)|802|(0)|805|(0)|810|(0)|813|(0)|816|(0)|824|(0)|827|(0)(0)|830|(0)|833|(0)|838|(0)|841|(0)|881|(0)|884|(0)|887|(0)|890|(0)|893|(0)|896|(0)|899|(0)|902|(0)(0)|905|(0)|908|(0)(0)|938|(0)(0)|944|(0)|947|(0)|967|(0)|970|(1:971)|2151|974|(0)|990|(0)|993|(0)|996|(0)|999|(0)|1002|(0)(0)|1011|(0)|1014|(0)(0)|1021|(0)(0)|1030|(0)|1033|(0)|1043|(0)|1046|(0)|1049|(0)(0)|1056|(0)|1059|(0)(0)|1062|(0)|1065|(0)|1068|(0)|1071|(0)|1074|(0)|1077|(0)|1080|(0)|1083|(0)|1086|(0)|1089|(0)|1094|(0)|1097|(0)|1102|(0)|1105|(0)(0)|1108|(0)|1111|(0)|1118|(0)|1121|(0)|1134|(0)|1137|(0)|1143|(0)|1146|(0)|1149|(0)|1152|(0)|1157|(0)|1160|(0)|1180|(0)|1183|(0)|1186|(0)|1201|(0)|1204|(0)(0)|1207|(0)|1210|(0)|1213|(0)|1216|(0)(0)|1223|(0)|1226|(0)|1230|(0)|1233|(0)(0)|1242|(0)(0)|1246|(0)|1249|(0)|1281|(0)|1284|(0)(0)|1287|(0)|1290|(0)|1293|(0)|1299|(0)|1302|(0)(0)|1305|(0)|1308|(0)|1311|(0)|1314|(0)|1326|(0)|1329|(0)|1347|(0)|1350|(0)(0)|1357|(0)|1388|(0)|1391|(0)|1417|(0)|1420|(1:1421)|2166|1424|(0)|1427|(0)|1438|(0)|1441|(0)|1449|(0)|1452|(0)|1473|(0)|1476|(0)|1490|(0)|1493|(1:1494)|2174|1497|(0)|1500|(1:1501)|2175|1504|(0)|1507|(0)|1510|(0)(0)|1521|1517|(0)|1532|(0)|1535|(0)|1538|(0)|1541|(0)(0)|1544|(0)|1553|(0)|1556|(0)(0)|1559|(0)|1568|(0)|1571|(0)(0)|1574|(0)|1583|(0)|1586|(0)|1589|(0)(0)|1601|(0)|1604|(0)(0)|1616|(0)|1619|(0)(0)|1624|(0)|1627|(0)|1632|(0)|1635|(0)|1638|(0)(0)|1660|(0)|1663|(0)|1666|(0)|1669|(0)|1709|(0)|1712|(0)|1715|(0)|1718|(0)|1723|(0)|1726|(0)|1729|(0)|1732|(0)|1735|(0)(0)|1738|(0)|1741|(0)|1744|(0)|1747|(0)|1750|(0)|1753|(0)|1756|(0)|1759|(0)|1762|(0)|1765|(0)|1768|(0)|1771|(0)|1774|(0)(0)|1785|(0)(0)|1796|(0)(0)|1799|(0)(0)|1812|(0)(0)|1819|(0)(0)|1823|(0)|1826|(0)(0)|1829|(0)|1832|(0)|1845|(0)|1848|(0)|1851|(0)|1858|(0)|1861|(0)|1864|(0)(0)|1867|(0)|1870|(0)|1873|(0)|1876|(0)(0)|1884|(0)|1887|(0)|1890|(0)|1893|(0)|1898|(0)|1901|(0)|1904|2127|1933|1936|(0)|1939|(0)|1957|(0)|1960|(0)(0)|1965|(0)|1968|(0)|1971|(0)|1976|(0)|1979|(0)|1982|(0)|1985|(0)|1990|(0)|1993|(0)|1998|(0)|2001|(0)|2004|(0)|2007|(0)|2010|(0)|2036|(0)|2039|(1:2040)|2184|2043|(0)|2046|(0)|2054|(0)|2081|(0)|2084|(0)|2087|(0)(0)|2090|(0)|2093|2129|2100|(0)|2103|(0)|2106|(0)|2109|(0)|2112|2115|(0)|2118|(0)|2121|2122) */
    /* JADX WARN: Code restructure failed: missing block: B:1934:0x273b, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1935:0x273c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.wa.nor.pub7", "osu", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:2113:0x2adf, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2114:0x2ae0, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.wa.nor.pub7", "osu", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r2));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x16d8  */
    /* JADX WARN: Removed duplicated region for block: B:1004:0x16e2  */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x16fc  */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x170a  */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x171b  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x173a  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x1748  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:1045:0x176f  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x1786  */
    /* JADX WARN: Removed duplicated region for block: B:1051:0x1794  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x179b  */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x17b4  */
    /* JADX WARN: Removed duplicated region for block: B:1061:0x17c2  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x17cc  */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x17df  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:1070:0x17e9  */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x17f8  */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x1805  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x1818  */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x182b  */
    /* JADX WARN: Removed duplicated region for block: B:1085:0x1835  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x1841  */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x184d  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x185e  */
    /* JADX WARN: Removed duplicated region for block: B:1099:0x1868  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x187d  */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x1899  */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x18a7  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x18b1  */
    /* JADX WARN: Removed duplicated region for block: B:1120:0x18d7  */
    /* JADX WARN: Removed duplicated region for block: B:1123:0x18e1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x1913  */
    /* JADX WARN: Removed duplicated region for block: B:1139:0x191d  */
    /* JADX WARN: Removed duplicated region for block: B:1145:0x192e  */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x1941  */
    /* JADX WARN: Removed duplicated region for block: B:1151:0x1954  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x1962  */
    /* JADX WARN: Removed duplicated region for block: B:1159:0x1978  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:1162:0x1986  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x19ac  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x19d0  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x19e2  */
    /* JADX WARN: Removed duplicated region for block: B:1177:0x19ed  */
    /* JADX WARN: Removed duplicated region for block: B:1179:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:1182:0x1a01  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x1a0e  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x1a1c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:1203:0x1a61  */
    /* JADX WARN: Removed duplicated region for block: B:1206:0x1a72  */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x1a7e  */
    /* JADX WARN: Removed duplicated region for block: B:1212:0x1a8a  */
    /* JADX WARN: Removed duplicated region for block: B:1215:0x1a96  */
    /* JADX WARN: Removed duplicated region for block: B:1218:0x1aa0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x1aad  */
    /* JADX WARN: Removed duplicated region for block: B:1225:0x1abd  */
    /* JADX WARN: Removed duplicated region for block: B:1228:0x1ad3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1232:0x1ae0  */
    /* JADX WARN: Removed duplicated region for block: B:1235:0x1aea  */
    /* JADX WARN: Removed duplicated region for block: B:1244:0x1b08 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1245:0x1b0a  */
    /* JADX WARN: Removed duplicated region for block: B:1248:0x1b0f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:1251:0x1b19  */
    /* JADX WARN: Removed duplicated region for block: B:1262:0x1b41  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x1b67  */
    /* JADX WARN: Removed duplicated region for block: B:1274:0x1b88  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:1283:0x1ba5  */
    /* JADX WARN: Removed duplicated region for block: B:1286:0x1baf  */
    /* JADX WARN: Removed duplicated region for block: B:1289:0x1bbb  */
    /* JADX WARN: Removed duplicated region for block: B:1292:0x1bc8  */
    /* JADX WARN: Removed duplicated region for block: B:1295:0x1bd3  */
    /* JADX WARN: Removed duplicated region for block: B:1301:0x1bf3  */
    /* JADX WARN: Removed duplicated region for block: B:1304:0x1c07  */
    /* JADX WARN: Removed duplicated region for block: B:1307:0x1c1a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:1310:0x1c2d  */
    /* JADX WARN: Removed duplicated region for block: B:1313:0x1c40  */
    /* JADX WARN: Removed duplicated region for block: B:1316:0x1c4a  */
    /* JADX WARN: Removed duplicated region for block: B:1328:0x1c72  */
    /* JADX WARN: Removed duplicated region for block: B:1331:0x1c86  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:1349:0x1cfc  */
    /* JADX WARN: Removed duplicated region for block: B:1352:0x1d06  */
    /* JADX WARN: Removed duplicated region for block: B:1359:0x1d20  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:1371:0x1d4b  */
    /* JADX WARN: Removed duplicated region for block: B:1374:0x1d5c  */
    /* JADX WARN: Removed duplicated region for block: B:1377:0x1d6a  */
    /* JADX WARN: Removed duplicated region for block: B:1380:0x1d75  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x1d82  */
    /* JADX WARN: Removed duplicated region for block: B:1386:0x1d91  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x1da6  */
    /* JADX WARN: Removed duplicated region for block: B:1393:0x1db0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:1404:0x1dd6 A[LOOP:18: B:1402:0x1dd0->B:1404:0x1dd6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1405:0x1dee  */
    /* JADX WARN: Removed duplicated region for block: B:1406:0x1df0  */
    /* JADX WARN: Removed duplicated region for block: B:1407:0x1df2  */
    /* JADX WARN: Removed duplicated region for block: B:1408:0x1df6  */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x1df9  */
    /* JADX WARN: Removed duplicated region for block: B:1412:0x1e00  */
    /* JADX WARN: Removed duplicated region for block: B:1415:0x1e0a  */
    /* JADX WARN: Removed duplicated region for block: B:1416:0x1e0d  */
    /* JADX WARN: Removed duplicated region for block: B:1419:0x1e14  */
    /* JADX WARN: Removed duplicated region for block: B:1423:0x1e2e A[LOOP:19: B:1421:0x1e28->B:1423:0x1e2e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1426:0x1e4a  */
    /* JADX WARN: Removed duplicated region for block: B:1429:0x1e58  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:1440:0x1e91  */
    /* JADX WARN: Removed duplicated region for block: B:1443:0x1e9f  */
    /* JADX WARN: Removed duplicated region for block: B:1448:0x1eb5 A[LOOP:21: B:1446:0x1eaf->B:1448:0x1eb5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1451:0x1ed1  */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x1edb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:1475:0x1f26  */
    /* JADX WARN: Removed duplicated region for block: B:1478:0x1f30  */
    /* JADX WARN: Removed duplicated region for block: B:1487:0x1f50 A[LOOP:22: B:1485:0x1f4a->B:1487:0x1f50, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:1492:0x1f72  */
    /* JADX WARN: Removed duplicated region for block: B:1496:0x1f8c A[LOOP:23: B:1494:0x1f86->B:1496:0x1f8c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1499:0x1fa8  */
    /* JADX WARN: Removed duplicated region for block: B:1503:0x1fc2 A[LOOP:24: B:1501:0x1fbc->B:1503:0x1fc2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1506:0x1fde  */
    /* JADX WARN: Removed duplicated region for block: B:1509:0x1ff1  */
    /* JADX WARN: Removed duplicated region for block: B:1512:0x1ffb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:1520:0x2013  */
    /* JADX WARN: Removed duplicated region for block: B:1534:0x2049  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x205a  */
    /* JADX WARN: Removed duplicated region for block: B:1540:0x2071  */
    /* JADX WARN: Removed duplicated region for block: B:1543:0x207b  */
    /* JADX WARN: Removed duplicated region for block: B:1546:0x2085  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:1555:0x20a2  */
    /* JADX WARN: Removed duplicated region for block: B:1558:0x20ac  */
    /* JADX WARN: Removed duplicated region for block: B:1561:0x20b6  */
    /* JADX WARN: Removed duplicated region for block: B:1570:0x20d3  */
    /* JADX WARN: Removed duplicated region for block: B:1573:0x20dd  */
    /* JADX WARN: Removed duplicated region for block: B:1576:0x20e7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:1585:0x2104  */
    /* JADX WARN: Removed duplicated region for block: B:1588:0x2117  */
    /* JADX WARN: Removed duplicated region for block: B:1591:0x2125  */
    /* JADX WARN: Removed duplicated region for block: B:1595:0x212d  */
    /* JADX WARN: Removed duplicated region for block: B:1597:0x2131  */
    /* JADX WARN: Removed duplicated region for block: B:1600:0x213f  */
    /* JADX WARN: Removed duplicated region for block: B:1603:0x214e  */
    /* JADX WARN: Removed duplicated region for block: B:1606:0x215c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:1610:0x2164  */
    /* JADX WARN: Removed duplicated region for block: B:1612:0x2168  */
    /* JADX WARN: Removed duplicated region for block: B:1615:0x2176  */
    /* JADX WARN: Removed duplicated region for block: B:1618:0x2185  */
    /* JADX WARN: Removed duplicated region for block: B:1621:0x2193  */
    /* JADX WARN: Removed duplicated region for block: B:1626:0x21a4  */
    /* JADX WARN: Removed duplicated region for block: B:1629:0x21ae  */
    /* JADX WARN: Removed duplicated region for block: B:1634:0x21c8  */
    /* JADX WARN: Removed duplicated region for block: B:1637:0x21e9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:1640:0x21f3  */
    /* JADX WARN: Removed duplicated region for block: B:1642:0x21fb  */
    /* JADX WARN: Removed duplicated region for block: B:1644:0x21ff  */
    /* JADX WARN: Removed duplicated region for block: B:1647:0x2209  */
    /* JADX WARN: Removed duplicated region for block: B:1659:0x222c  */
    /* JADX WARN: Removed duplicated region for block: B:1662:0x2240  */
    /* JADX WARN: Removed duplicated region for block: B:1665:0x224e  */
    /* JADX WARN: Removed duplicated region for block: B:1668:0x225b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:1671:0x2265  */
    /* JADX WARN: Removed duplicated region for block: B:1675:0x2270  */
    /* JADX WARN: Removed duplicated region for block: B:1678:0x227a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:1711:0x2303  */
    /* JADX WARN: Removed duplicated region for block: B:1714:0x2316  */
    /* JADX WARN: Removed duplicated region for block: B:1717:0x232d  */
    /* JADX WARN: Removed duplicated region for block: B:1720:0x233b  */
    /* JADX WARN: Removed duplicated region for block: B:1725:0x238d  */
    /* JADX WARN: Removed duplicated region for block: B:1728:0x23aa  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:1731:0x23b8  */
    /* JADX WARN: Removed duplicated region for block: B:1734:0x23c5  */
    /* JADX WARN: Removed duplicated region for block: B:1737:0x23e9  */
    /* JADX WARN: Removed duplicated region for block: B:1740:0x23f4  */
    /* JADX WARN: Removed duplicated region for block: B:1743:0x2407  */
    /* JADX WARN: Removed duplicated region for block: B:1746:0x2418  */
    /* JADX WARN: Removed duplicated region for block: B:1749:0x2425  */
    /* JADX WARN: Removed duplicated region for block: B:1752:0x2432  */
    /* JADX WARN: Removed duplicated region for block: B:1755:0x244d  */
    /* JADX WARN: Removed duplicated region for block: B:1758:0x245e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:1761:0x2485  */
    /* JADX WARN: Removed duplicated region for block: B:1764:0x249c  */
    /* JADX WARN: Removed duplicated region for block: B:1767:0x24a6  */
    /* JADX WARN: Removed duplicated region for block: B:1770:0x24b3  */
    /* JADX WARN: Removed duplicated region for block: B:1773:0x24bd  */
    /* JADX WARN: Removed duplicated region for block: B:1776:0x24c8  */
    /* JADX WARN: Removed duplicated region for block: B:1787:0x24ec  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:1798:0x2511  */
    /* JADX WARN: Removed duplicated region for block: B:1801:0x251e  */
    /* JADX WARN: Removed duplicated region for block: B:1814:0x2544  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:1821:0x255a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1825:0x256d  */
    /* JADX WARN: Removed duplicated region for block: B:1828:0x2577  */
    /* JADX WARN: Removed duplicated region for block: B:1831:0x2584  */
    /* JADX WARN: Removed duplicated region for block: B:1834:0x258e  */
    /* JADX WARN: Removed duplicated region for block: B:1838:0x2598  */
    /* JADX WARN: Removed duplicated region for block: B:1843:0x25a8  */
    /* JADX WARN: Removed duplicated region for block: B:1847:0x25b5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:1850:0x25c2  */
    /* JADX WARN: Removed duplicated region for block: B:1853:0x25cc  */
    /* JADX WARN: Removed duplicated region for block: B:1860:0x25e6  */
    /* JADX WARN: Removed duplicated region for block: B:1863:0x25f3  */
    /* JADX WARN: Removed duplicated region for block: B:1866:0x25fd  */
    /* JADX WARN: Removed duplicated region for block: B:1869:0x2610  */
    /* JADX WARN: Removed duplicated region for block: B:1872:0x2623  */
    /* JADX WARN: Removed duplicated region for block: B:1875:0x2636  */
    /* JADX WARN: Removed duplicated region for block: B:1878:0x2640  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:1886:0x265b  */
    /* JADX WARN: Removed duplicated region for block: B:1889:0x266e  */
    /* JADX WARN: Removed duplicated region for block: B:1892:0x2688  */
    /* JADX WARN: Removed duplicated region for block: B:1895:0x2699  */
    /* JADX WARN: Removed duplicated region for block: B:1900:0x26ac  */
    /* JADX WARN: Removed duplicated region for block: B:1903:0x26b9  */
    /* JADX WARN: Removed duplicated region for block: B:1905:0x26c3  */
    /* JADX WARN: Removed duplicated region for block: B:1906:0x26c6  */
    /* JADX WARN: Removed duplicated region for block: B:1907:0x26c9  */
    /* JADX WARN: Removed duplicated region for block: B:1908:0x26cd  */
    /* JADX WARN: Removed duplicated region for block: B:1909:0x26d1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:1910:0x26d4  */
    /* JADX WARN: Removed duplicated region for block: B:1911:0x26d7  */
    /* JADX WARN: Removed duplicated region for block: B:1912:0x26db  */
    /* JADX WARN: Removed duplicated region for block: B:1913:0x26de  */
    /* JADX WARN: Removed duplicated region for block: B:1914:0x26e1  */
    /* JADX WARN: Removed duplicated region for block: B:1915:0x26e5  */
    /* JADX WARN: Removed duplicated region for block: B:1916:0x26ef  */
    /* JADX WARN: Removed duplicated region for block: B:1918:0x26f3  */
    /* JADX WARN: Removed duplicated region for block: B:1924:0x270d  */
    /* JADX WARN: Removed duplicated region for block: B:1925:0x2710  */
    /* JADX WARN: Removed duplicated region for block: B:1926:0x2713  */
    /* JADX WARN: Removed duplicated region for block: B:1928:0x2719  */
    /* JADX WARN: Removed duplicated region for block: B:1930:0x271f  */
    /* JADX WARN: Removed duplicated region for block: B:1932:0x2725  */
    /* JADX WARN: Removed duplicated region for block: B:1938:0x274c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:1941:0x275c  */
    /* JADX WARN: Removed duplicated region for block: B:1959:0x27bb  */
    /* JADX WARN: Removed duplicated region for block: B:1962:0x27c9  */
    /* JADX WARN: Removed duplicated region for block: B:1967:0x27e2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:1970:0x27ef  */
    /* JADX WARN: Removed duplicated region for block: B:1973:0x27fc  */
    /* JADX WARN: Removed duplicated region for block: B:1978:0x2822  */
    /* JADX WARN: Removed duplicated region for block: B:1981:0x282f  */
    /* JADX WARN: Removed duplicated region for block: B:1984:0x2844  */
    /* JADX WARN: Removed duplicated region for block: B:1987:0x284e  */
    /* JADX WARN: Removed duplicated region for block: B:1992:0x285f  */
    /* JADX WARN: Removed duplicated region for block: B:1995:0x286d  */
    /* JADX WARN: Removed duplicated region for block: B:2000:0x2885  */
    /* JADX WARN: Removed duplicated region for block: B:2003:0x2893  */
    /* JADX WARN: Removed duplicated region for block: B:2006:0x289e  */
    /* JADX WARN: Removed duplicated region for block: B:2009:0x28ab  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x052f A[LOOP:0: B:198:0x0529->B:200:0x052f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2012:0x28b5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:2021:0x28d6  */
    /* JADX WARN: Removed duplicated region for block: B:2026:0x28f7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:2035:0x291b A[LOOP:26: B:2033:0x2915->B:2035:0x291b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2038:0x2937  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:2042:0x2951 A[LOOP:27: B:2040:0x294b->B:2042:0x2951, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2045:0x296d  */
    /* JADX WARN: Removed duplicated region for block: B:2048:0x297b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:2053:0x2991 A[LOOP:28: B:2051:0x298b->B:2053:0x2991, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2056:0x29af  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:2071:0x29eb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:2083:0x2a2d  */
    /* JADX WARN: Removed duplicated region for block: B:2086:0x2a43  */
    /* JADX WARN: Removed duplicated region for block: B:2089:0x2a57  */
    /* JADX WARN: Removed duplicated region for block: B:2092:0x2a65  */
    /* JADX WARN: Removed duplicated region for block: B:2094:0x2a74  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:2102:0x2aa0 A[Catch: all -> 0x2adf, TryCatch #2 {all -> 0x2adf, blocks: (B:2100:0x2a97, B:2102:0x2aa0, B:2103:0x2aa4, B:2105:0x2ab3, B:2106:0x2ab7, B:2109:0x2abf, B:2111:0x2ac8, B:2112:0x2acc), top: B:2129:0x2a97 }] */
    /* JADX WARN: Removed duplicated region for block: B:2105:0x2ab3 A[Catch: all -> 0x2adf, TryCatch #2 {all -> 0x2adf, blocks: (B:2100:0x2a97, B:2102:0x2aa0, B:2103:0x2aa4, B:2105:0x2ab3, B:2106:0x2ab7, B:2109:0x2abf, B:2111:0x2ac8, B:2112:0x2acc), top: B:2129:0x2a97 }] */
    /* JADX WARN: Removed duplicated region for block: B:2108:0x2abd  */
    /* JADX WARN: Removed duplicated region for block: B:2111:0x2ac8 A[Catch: all -> 0x2adf, TryCatch #2 {all -> 0x2adf, blocks: (B:2100:0x2a97, B:2102:0x2aa0, B:2103:0x2aa4, B:2105:0x2ab3, B:2106:0x2ab7, B:2109:0x2abf, B:2111:0x2ac8, B:2112:0x2acc), top: B:2129:0x2a97 }] */
    /* JADX WARN: Removed duplicated region for block: B:2117:0x2af0  */
    /* JADX WARN: Removed duplicated region for block: B:2120:0x2afd  */
    /* JADX WARN: Removed duplicated region for block: B:2125:0x2016 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08c3  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0aed  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0f00  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0f10  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0f2a  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0f38  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0f4f  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0f59  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0f93  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0f9d  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0fd5  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0fdf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0ff8  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x1008  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x1015  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x101f  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x102c  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x1047  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x1061  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x106b  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x109d  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x10aa  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x10b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x10dd  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x10e7  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x1105  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x1117  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x114a  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x1158  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x116f  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x117d  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1192  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x11a9  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x11ca  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x11e8  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x1206  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x121b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x1232  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x1249  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x1260  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x1277  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x1282  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x1293  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x1305  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x130f  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x131b  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x1329  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x1335  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x1344  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x1354  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x1362  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x136e  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x1378  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x138d  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x13a3  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x13ad  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x13c2  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x13d8  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x13e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:832:0x13ef  */
    /* JADX WARN: Removed duplicated region for block: B:835:0x13f9  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x140e  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x1418  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x1456  */
    /* JADX WARN: Removed duplicated region for block: B:852:0x1458  */
    /* JADX WARN: Removed duplicated region for block: B:853:0x145b  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x145f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x1474  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1476  */
    /* JADX WARN: Removed duplicated region for block: B:869:0x1491  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x14af  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x14b2  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x14b5  */
    /* JADX WARN: Removed duplicated region for block: B:880:0x14b9  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x14c1  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x14cf  */
    /* JADX WARN: Removed duplicated region for block: B:889:0x14dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x14e9  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x14f7  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x1502  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x150f  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x1519  */
    /* JADX WARN: Removed duplicated region for block: B:907:0x1528  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x1536  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x15a1  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x15b8  */
    /* JADX WARN: Removed duplicated region for block: B:949:0x15c6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x15da A[LOOP:13: B:952:0x15d4->B:954:0x15da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:955:0x15f2  */
    /* JADX WARN: Removed duplicated region for block: B:962:0x1613  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x1617  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x1621  */
    /* JADX WARN: Removed duplicated region for block: B:969:0x1628  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x1642 A[LOOP:14: B:971:0x163c->B:973:0x1642, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:976:0x166a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x169d  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x16aa  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x16c1  */
    /* JADX WARN: Type inference failed for: r13v83, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v420, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v826, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v997, types: [com.ss.android.ugc.aweme.wavepublish.infini.utils.MixedMaterialsPublishTimer] */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v276, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r2v278, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r2v372, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r2v382, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r2v459, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r2v471, types: [com.ss.android.ugc.aweme.wavepublish.infini.compile.helper.InfiniCompilerDataCollectUtils] */
    /* JADX WARN: Type inference failed for: r2v513 */
    /* JADX WARN: Type inference failed for: r2v607 */
    /* JADX WARN: Type inference failed for: r2v625 */
    /* JADX WARN: Type inference failed for: r2v680 */
    /* JADX WARN: Type inference failed for: r2v681 */
    /* JADX WARN: Type inference failed for: r2v830 */
    /* JADX WARN: Type inference failed for: r2v831 */
    /* JADX WARN: Type inference failed for: r2v832 */
    /* JADX WARN: Type inference failed for: r2v833 */
    /* JADX WARN: Type inference failed for: r2v834 */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0T3x] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v93 */
    @Override // X.C0T6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r44, int r45, java.lang.Object r46, java.lang.Object r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 11021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor.LJ(int, int, java.lang.Object, java.lang.Object, boolean):void");
    }

    public final String LJIIJJI() {
        InterfaceC744940T3x interfaceC744940T3x = this.LJI;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        if (!interfaceC744940T3x.km()) {
            InterfaceC744940T3x interfaceC744940T3x3 = this.LJI;
            if (interfaceC744940T3x3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x3 = null;
            }
            if (interfaceC744940T3x3.pn()) {
                return "video_edit_page";
            }
        }
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJI;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x2 = interfaceC744940T3x4;
        }
        return interfaceC744940T3x2.getEditReportModel().getEnterFrom();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishBusinessMonitor(Object netTag) {
        super(netTag, CollectionsKt__CollectionsKt.listOf((Object[]) new PublishNodeTag[]{PublishNodeTag.COMPILE, PublishNodeTag.CREATE_AWEME, PublishNodeTag.UPLOAD, PublishNodeTag.REMOTE_AUTH, PublishNodeTag.SERIAL_UPLOAD_NEW_ARCH, PublishNodeTag.PARALLEL_UPLOAD_NEW_ARCH}));
        Intrinsics.checkNotNullParameter(netTag, "netTag");
    }

    @Override // X.C0T6T, X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        PublishNodeTag publishNodeTag;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event);
        C0T40 c0t40 = this.LJIJ;
        if (c0t40 != null && c0t40.LIZ) {
            C745150T4s c745150T4s = c0t40.LIZJ;
            if (c745150T4s != null && c745150T4s.LIZJ) {
                publishNodeTag = PublishNodeTag.SERIAL_UPLOAD_NEW_ARCH;
            } else {
                publishNodeTag = PublishNodeTag.PARALLEL_UPLOAD_NEW_ARCH;
            }
        } else {
            publishNodeTag = PublishNodeTag.UPLOAD;
        }
        Object obj = event.LIZ;
        if (obj == publishNodeTag) {
            if (event instanceof C0T6X) {
                this.LJIILIIL = event.LIZIZ;
            } else if (event instanceof C0T6V) {
                this.LJIILJJIL = event.LIZIZ;
            }
        } else if (obj == PublishNodeTag.COMPILE) {
            if (event instanceof C0T6V) {
                this.LJIILL = event.LIZIZ;
            }
        } else if (obj == PublishNodeTag.CREATE_AWEME) {
            if ((event instanceof C0T6V) || (event instanceof C0T6Z)) {
                this.LJIILLIIL = event.LIZIZ;
            }
        } else if (obj == PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK) {
            if (event instanceof C0T6X) {
                this.LJIILIIL = event.LIZIZ;
            }
        } else if (obj == PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK) {
            if (event instanceof C0T6V) {
                this.LJIILJJIL = event.LIZIZ;
            }
        } else if (obj == PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK) {
            if (event instanceof C0T6V) {
                this.LJIILL = event.LIZIZ;
            }
        } else if (Intrinsics.areEqual(obj, "InfiniSingleVideoPublisher") && (event instanceof C0T6X)) {
            this.LJIIL = event.LIZIZ;
        }
        MixedMaterialsPublishTimer mixedMaterialsPublishTimer = this.LJIIZILJ;
        if (mixedMaterialsPublishTimer != null) {
            mixedMaterialsPublishTimer.onNetEvent(event);
        }
    }

    public static void LJIIL(InterfaceC744940T3x interfaceC744940T3x, CreateBaseAwemeResponse createBaseAwemeResponse) {
        CreativeMonitorExperiment.LJII("ic_publish_finish", new ALambdaS491S0200000_18(interfaceC744940T3x, createBaseAwemeResponse, 280));
    }

    public static String LJIILJJIL(Integer num, Integer num2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(num);
        sb.append('*');
        sb.append(num2);
        return StringBuilderCache.release(sb);
    }

    public static void LJI(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        long jLongValue;
        String str;
        String strValueOf;
        Long publicTime = interfaceC744940T3x.getPublishModel().getPublicTime();
        if (publicTime != null) {
            jLongValue = publicTime.longValue();
        } else {
            jLongValue = 0;
        }
        boolean zLIZ = ScheduledPublishHelper.LIZ(interfaceC744940T3x.Ri());
        if (zLIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_scheduled", str);
        if (zLIZ) {
            strValueOf = String.valueOf(jLongValue / 1000);
        } else {
            strValueOf = "";
        }
        eventMapBuilder.appendParam("scheduled_time", strValueOf);
    }

    public static void LJIIJ(EventMapBuilder eventMapBuilder, RedPacketInfo redPacketInfo) {
        String str;
        if (redPacketInfo != null) {
            if (redPacketInfo.isMicroGameSwitchOn()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilder.appendParam("is_mg_redpacket", str);
            eventMapBuilder.appendParam("redpacket_id", redPacketInfo.getRedPacketId());
            eventMapBuilder.appendParam("redpacket_coupon_id", redPacketInfo.getCouponId());
            eventMapBuilder.appendParam("redpacket_number", redPacketInfo.getRedPacketNum());
        }
    }

    public static void LJIILIIL(CreateBaseAwemeResponse createBaseAwemeResponse, InterfaceC744940T3x interfaceC744940T3x) {
        if (!C2268221DjV.LIZ().getAccountService().getCurUser().canChangedXGPermission() || !interfaceC744940T3x.getEditReportModel().getHasReportXGPermission()) {
            return;
        }
        CreativeMonitorExperiment.LJII("douxi_visibility_type", new ALambdaS46S0210000_18(createBaseAwemeResponse, true, interfaceC744940T3x, 8));
    }

    public static void LJFF(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        String str;
        int textLength;
        if (interfaceC744940T3x.fp()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilder.appendParam("sync_mode", str);
        eventMapBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        if (interfaceC744940T3x.isImageEditMode() && interfaceC744940T3x.Jl() > 1) {
            interfaceC744940T3x.jm(eventMapBuilder);
        }
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3x.LJJIIJZLJL();
        int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
        int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
        eventMapBuilder.appendParam("video_cnt", iIntValue);
        eventMapBuilder.appendParam("pic_cnt", iIntValue2);
        if (interfaceC744940T3x.Fl()) {
            EditOriginTextModel editOriginTextModelPn = interfaceC744940T3x.Pn();
            if (editOriginTextModelPn != null) {
                textLength = editOriginTextModelPn.getTextLength();
            } else {
                textLength = 0;
            }
            eventMapBuilder.appendParam("string_num", textLength);
            return;
        }
        eventMapBuilder.appendParam("string_num", interfaceC744940T3x.io());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel r7) {
        /*
            java.lang.String r5 = "1"
            r4 = 0
            if (r7 == 0) goto L4c
            java.lang.String r0 = r7.getAppUrl()
            if (r0 == 0) goto L46
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "_is_from_game_publisher"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L25
            java.lang.String r0 = "game_id"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2a
        L21:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2a
            goto L3b
        L25:
            java.lang.String r1 = r7.getAppId()     // Catch: java.lang.Throwable -> L2a
            goto L21
        L2a:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.wa.nor.pub7"
            java.lang.String r0 = "apmicgap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        L3b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L42
            r1 = r4
        L42:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L4e
        L46:
            java.lang.String r1 = r7.getAppId()
            if (r1 != 0) goto L4e
        L4c:
            java.lang.String r1 = ""
        L4e:
            java.lang.String r0 = "mp_id"
            r6.appendParam(r0, r1)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "micro_game"
            r6.appendParam(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor.LJIIIIZZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel):void");
    }

    public static void LJIIIZ(EventMapBuilder eventMapBuilder, PublishSafeModel publishSafeModel) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        long jLongValue9;
        long jLongValue10;
        long jCurrentTimeMillis;
        Long enterEditPageTime = publishSafeModel.getEnterEditPageTime();
        long jLongValue11 = 0;
        if (enterEditPageTime != null) {
            jLongValue = enterEditPageTime.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilder.appendParam("publish_safe_enter_edit_page_time", jLongValue);
        Long enterPublishPageTime = publishSafeModel.getEnterPublishPageTime();
        if (enterPublishPageTime != null) {
            jLongValue2 = enterPublishPageTime.longValue();
        } else {
            jLongValue2 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_enter_publish_page_time", jLongValue2);
        Long clickStoryPublishBtnTime = publishSafeModel.getClickStoryPublishBtnTime();
        if (clickStoryPublishBtnTime != null) {
            jLongValue3 = clickStoryPublishBtnTime.longValue();
        } else {
            jLongValue3 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_click_story_publish_btn_time", jLongValue3);
        Long clickSaveDraftBtnTime = publishSafeModel.getClickSaveDraftBtnTime();
        if (clickSaveDraftBtnTime != null) {
            jLongValue4 = clickSaveDraftBtnTime.longValue();
        } else {
            jLongValue4 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_click_save_draft_btn_time", jLongValue4);
        Long clickPublishBtnTime = publishSafeModel.getClickPublishBtnTime();
        if (clickPublishBtnTime != null) {
            jLongValue5 = clickPublishBtnTime.longValue();
        } else {
            jLongValue5 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_click_publish_btn_time", jLongValue5);
        Long prePublishTaskStartTime = publishSafeModel.getPrePublishTaskStartTime();
        if (prePublishTaskStartTime != null) {
            jLongValue6 = prePublishTaskStartTime.longValue();
        } else {
            jLongValue6 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_pre_publish_task_start_time", jLongValue6);
        Long preSyntheticTaskStartTime = publishSafeModel.getPreSyntheticTaskStartTime();
        if (preSyntheticTaskStartTime != null) {
            jLongValue7 = preSyntheticTaskStartTime.longValue();
        } else {
            jLongValue7 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_pre_synthetic_task_start_time", jLongValue7);
        Long publishTaskStartTime = publishSafeModel.getPublishTaskStartTime();
        if (publishTaskStartTime != null) {
            jLongValue8 = publishTaskStartTime.longValue();
        } else {
            jLongValue8 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_publish_task_start_time", jLongValue8);
        Long publishTaskUploadFinishTime = publishSafeModel.getPublishTaskUploadFinishTime();
        if (publishTaskUploadFinishTime != null) {
            jLongValue9 = publishTaskUploadFinishTime.longValue();
        } else {
            jLongValue9 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_publish_task_upload_finish_time", jLongValue9);
        Long publishTaskCreateAwemeStartTime = publishSafeModel.getPublishTaskCreateAwemeStartTime();
        if (publishTaskCreateAwemeStartTime != null) {
            jLongValue10 = publishTaskCreateAwemeStartTime.longValue();
        } else {
            jLongValue10 = 0;
        }
        eventMapBuilder.appendParam("publish_safe_publish_task_create_aweme_start_time", jLongValue10);
        Long publishTaskFinishTime = publishSafeModel.getPublishTaskFinishTime();
        if (publishTaskFinishTime != null) {
            jCurrentTimeMillis = publishTaskFinishTime.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        eventMapBuilder.appendParam("publish_safe_publish_task_finish_time", jCurrentTimeMillis);
        Long appRestartRecoverPublishTaskTime = publishSafeModel.getAppRestartRecoverPublishTaskTime();
        if (appRestartRecoverPublishTaskTime != null) {
            jLongValue11 = appRestartRecoverPublishTaskTime.longValue();
        }
        eventMapBuilder.appendParam("publish_safe_app_restart_recover_publish_task_time", jLongValue11);
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        InterfaceC744940T3x interfaceC744940T3x;
        Object next;
        Object next2;
        VideoPublishEditModel videoPublishEditModel;
        CreationData creationData;
        Object next3;
        Object next4;
        Object next5;
        Object next6;
        Object next7;
        Object next8;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            interfaceC744940T3x = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T41)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T41)) {
            next = null;
        }
        this.LJ = (C0T41) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C744950T3y)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C744950T3y)) {
            next2 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next2;
        this.LJFF = c744950T3y;
        C0T41 c0t41 = this.LJ;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        } else {
            creationData = null;
        }
        this.LJI = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next9 = it3.next();
            if (next9 instanceof PublishModel) {
                if (next9 != null) {
                    this.LJIIIZ = (PublishModel) next9;
                    Iterator<T> it4 = args.LIZ.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next3 = it4.next();
                            if (next3 == null || (next3 instanceof C0T5N)) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    if (!(next3 instanceof C0T5N)) {
                        next3 = null;
                    }
                    this.LJII = (C0T5N) next3;
                    Iterator<T> it5 = args.LIZ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next10 = it5.next();
                        if (next10 instanceof C745140T4r) {
                            if (next10 != null) {
                                this.LJIIIIZZ = (C745140T4r) next10;
                                Iterator<T> it6 = args.LIZ.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        next4 = it6.next();
                                        if (next4 == null || (next4 instanceof CloudCompileManager)) {
                                            break;
                                        }
                                    } else {
                                        next4 = null;
                                        break;
                                    }
                                }
                                if (!(next4 instanceof CloudCompileManager)) {
                                    next4 = null;
                                }
                                this.LJIIJ = (CloudCompileManager) next4;
                                Iterator<T> it7 = args.LIZ.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        next5 = it7.next();
                                        if (next5 == null || (next5 instanceof InfiniCloudCompileManager)) {
                                            break;
                                        }
                                    } else {
                                        next5 = null;
                                        break;
                                    }
                                }
                                if (!(next5 instanceof InfiniCloudCompileManager)) {
                                    next5 = null;
                                }
                                this.LJIIJJI = (InfiniCloudCompileManager) next5;
                                Iterator<T> it8 = args.LIZ.iterator();
                                while (true) {
                                    if (it8.hasNext()) {
                                        next6 = it8.next();
                                        if (next6 == null || (next6 instanceof C0TZU)) {
                                            break;
                                        }
                                    } else {
                                        next6 = null;
                                        break;
                                    }
                                }
                                boolean z = next6 instanceof C0TZU;
                                Iterator<T> it9 = args.LIZ.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        next7 = it9.next();
                                        if (next7 == null || (next7 instanceof C0T40)) {
                                            break;
                                        }
                                    } else {
                                        next7 = null;
                                        break;
                                    }
                                }
                                if (!(next7 instanceof C0T40)) {
                                    next7 = null;
                                }
                                this.LJIJ = (C0T40) next7;
                                Iterator<T> it10 = args.LIZ.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        next8 = it10.next();
                                        if (next8 == null || (next8 instanceof C747260TCv)) {
                                            break;
                                        }
                                    } else {
                                        next8 = null;
                                        break;
                                    }
                                }
                                if (!(next8 instanceof C747260TCv)) {
                                    next8 = null;
                                }
                                this.LJIJI = (C747260TCv) next8;
                                InterfaceC744940T3x interfaceC744940T3x2 = this.LJI;
                                if (interfaceC744940T3x2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                                } else {
                                    interfaceC744940T3x = interfaceC744940T3x2;
                                }
                                if (interfaceC744940T3x.isImageEditMode()) {
                                    this.LJIIZILJ = new MixedMaterialsPublishTimer();
                                }
                                C0T5T.LJ(new ALambdaS849S0100000_18(this, 929));
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    public static void LJII(EventMapBuilder eventMapBuilder, C0TGN c0tgn, List list) {
        long size;
        long size2 = 0;
        if (c0tgn != null) {
            try {
                Iterator it = ((ArrayList) c0tgn.LIZ).iterator();
                long length = 0;
                while (it.hasNext()) {
                    length += new File(((PublishImageModel) it.next()).getPath()).length();
                }
                int size3 = ((ArrayList) c0tgn.LIZ).size();
                eventMapBuilder.appendParam("images_group_compile_file_size", length);
                eventMapBuilder.appendParam("images_group_compile_file_count", size3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.pub7", "apimacom4d", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            long j = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            long size4 = 0;
            while (it2.hasNext()) {
                InfiniPackData infiniPackData = (InfiniPackData) it2.next();
                if (infiniPackData.getEditedData().getHasEdited()) {
                    i++;
                }
                String compileType = infiniPackData.getSyntheticData().getCompileType();
                if (Intrinsics.areEqual(compileType, "resize-img")) {
                    i2++;
                } else if (Intrinsics.areEqual(compileType, "resize-rgba")) {
                    i3++;
                }
                int i7 = C0T7E.LIZ[infiniPackData.getMode().ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 3) {
                            size4 += infiniPackData.getSyntheticData().getVideoUploadData().getSize();
                            i5++;
                            size = C0TGL.LIZIZ(infiniPackData).getSize();
                        }
                    } else {
                        size2 += infiniPackData.getSyntheticData().getImageUploadData().getSize();
                        i4++;
                    }
                } else {
                    size4 += infiniPackData.getSyntheticData().getVideoUploadData().getSize();
                    i5++;
                    size = C0TGL.LIZIZ(infiniPackData).getSize();
                }
                j += size;
                i6++;
            }
            eventMapBuilder.appendParam("infini_total_pack_count", list.size());
            eventMapBuilder.appendParam("infini_compile_edited_count", i);
            eventMapBuilder.appendParam("infini_resize_img_count", i2);
            eventMapBuilder.appendParam("infini_resize_rgba_count", i3);
            eventMapBuilder.appendParam("infini_compile_images_file_size", size2);
            eventMapBuilder.appendParam("infini_compile_images_file_count", i4);
            eventMapBuilder.appendParam("infini_compile_videos_file_size", size4);
            eventMapBuilder.appendParam("infini_compile_videos_file_count", i5);
            eventMapBuilder.appendParam("infini_compile_low_version_file_size", j);
            eventMapBuilder.appendParam("infini_compile_low_version_file_count", i6);
            eventMapBuilder.appendParam("infini_compile_total_file_size", size2 + size4 + j);
            eventMapBuilder.appendParam("infini_compile_total_file_count", i4 + i5 + i6);
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC744940T3x interfaceC744940T3x = this.LJI;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        LJIILIIL(null, interfaceC744940T3x);
        C1289670jYY.LJ = -1;
    }
}
